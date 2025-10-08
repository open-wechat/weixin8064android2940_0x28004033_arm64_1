package com.tencent.kinda.framework.widget.base;

import android.app.Activity;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.KActionSheet;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import java.util.List;
import tw4.g4;
import tw4.o4;
import tw4.t4;

/* loaded from: classes11.dex */
public class KindaActionSheetImpl implements KActionSheet {
    private String cancelTitle;
    private i1 sheet;
    private String title;
    private int mDestructiveIndex = -1;
    private List<String> buttonTitles = new ArrayList();
    private List<VoidCallback> buttonCallbacks = new ArrayList();

    @Override // com.tencent.kinda.gen.KActionSheet
    public void addButtonImpl(String str, VoidCallback voidCallback) {
        this.buttonTitles.add(str);
        this.buttonCallbacks.add(voidCallback);
    }

    @Override // com.tencent.kinda.gen.KActionSheet
    public boolean isShowing() {
        return false;
    }

    @Override // com.tencent.kinda.gen.KActionSheet
    public void setCancelButtonTitle(String str) {
        this.cancelTitle = str;
    }

    @Override // com.tencent.kinda.gen.KActionSheet
    public void setDestructiveIndex(int i16) {
        this.mDestructiveIndex = i16;
    }

    @Override // com.tencent.kinda.gen.KActionSheet
    public void setTitle(String str) {
        this.title = str;
    }

    @Override // com.tencent.kinda.gen.KActionSheet
    public void show() {
        final Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity();
        if (topOrUIPageFragmentActivity != null) {
            boolean z16 = this.title != null;
            this.sheet = new i1(topOrUIPageFragmentActivity, 1, z16);
            if (z16) {
                View viewInflate = ad.b(topOrUIPageFragmentActivity).inflate(R.layout.f45302by3, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(R.id.odb);
                textView.setText(this.title);
                textView.setTextSize(14.0f);
                textView.setGravity(17);
                this.sheet.r(viewInflate, false);
            }
            this.sheet.f198461i = new o4() { // from class: com.tencent.kinda.framework.widget.base.KindaActionSheetImpl.1
                @Override // tw4.o4
                public void onCreateMMMenu(g4 g4Var) {
                    int i16 = 0;
                    for (String str : KindaActionSheetImpl.this.buttonTitles) {
                        if (KindaActionSheetImpl.this.mDestructiveIndex < 0 || KindaActionSheetImpl.this.mDestructiveIndex != i16) {
                            g4Var.add(0, i16, 0, str);
                        } else {
                            g4Var.d(i16, topOrUIPageFragmentActivity.getResources().getColor(R.color.f35373ac), str);
                        }
                        i16++;
                    }
                }
            };
            this.sheet.f198469q = new t4() { // from class: com.tencent.kinda.framework.widget.base.KindaActionSheetImpl.2
                @Override // tw4.t4
                public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
                    if (i16 < KindaActionSheetImpl.this.buttonCallbacks.size()) {
                        ((VoidCallback) KindaActionSheetImpl.this.buttonCallbacks.get(i16)).call();
                    }
                }
            };
            String str = this.cancelTitle;
            if (str != null && !str.isEmpty()) {
                this.sheet.m(this.cancelTitle);
            }
            this.sheet.u();
        }
    }
}
