package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class p7 extends t4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o7 f160183a;

    public p7(o7 o7Var) {
        this.f160183a = o7Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.t4
    public void a(int i16) throws ClassNotFoundException {
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.PicWidget$1");
        final o7 o7Var = this.f160183a;
        if (i16 < 0) {
            o7Var.getClass();
            SnsMethodCalculate.markStartTimeMs("selectPhoto", "com.tencent.mm.plugin.sns.ui.PicWidget");
            rg0.j1.i();
            boolean zL = rg0.j1.u().l();
            MMActivity mMActivity = o7Var.f159994d;
            if (!zL) {
                tw4.u7.k(mMActivity, null);
                SnsMethodCalculate.markEndTimeMs("selectPhoto", "com.tencent.mm.plugin.sns.ui.PicWidget");
            } else if (o7Var.f160086g.c() >= 9) {
                tw4.e1.i(mMActivity, R.string.jgz, R.string.f46545yv);
                SnsMethodCalculate.markEndTimeMs("selectPhoto", "com.tencent.mm.plugin.sns.ui.PicWidget");
            } else {
                if (SnsTimeLineUI.x7()) {
                    o7Var.u();
                } else {
                    SnsMethodCalculate.markStartTimeMs("showAddPicDialog", "com.tencent.mm.plugin.sns.ui.PicWidget");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PicWidget", "showAddPicDialog: ", null);
                    try {
                        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) mMActivity, 1, false);
                        i1Var.f198461i = new tw4.o4() { // from class: com.tencent.mm.plugin.sns.ui.o7$$a
                            @Override // tw4.o4
                            public final void onCreateMMMenu(tw4.g4 g4Var) {
                                o7 o7Var2 = o7Var;
                                o7Var2.getClass();
                                SnsMethodCalculate.markStartTimeMs("lambda$showAddPicDialog$0", "com.tencent.mm.plugin.sns.ui.PicWidget");
                                boolean z16 = yy0.o1.f440449a;
                                MMActivity mMActivity2 = o7Var2.f159994d;
                                g4Var.f(0, mMActivity2.getString(R.string.f46378u4));
                                g4Var.f(1, mMActivity2.getString(R.string.f46386uc));
                                SnsMethodCalculate.markEndTimeMs("lambda$showAddPicDialog$0", "com.tencent.mm.plugin.sns.ui.PicWidget");
                            }
                        };
                        i1Var.f198469q = new tw4.t4() { // from class: com.tencent.mm.plugin.sns.ui.o7$$b
                            @Override // tw4.t4
                            public final void onMMMenuItemSelected(MenuItem menuItem, int i17) {
                                o7 o7Var2 = o7Var;
                                o7Var2.getClass();
                                SnsMethodCalculate.markStartTimeMs("lambda$showAddPicDialog$1", "com.tencent.mm.plugin.sns.ui.PicWidget");
                                int itemId = menuItem.getItemId();
                                if (itemId == 0) {
                                    o7Var2.q();
                                } else if (itemId == 1) {
                                    o7Var2.u();
                                }
                                SnsMethodCalculate.markEndTimeMs("lambda$showAddPicDialog$1", "com.tencent.mm.plugin.sns.ui.PicWidget");
                            }
                        };
                        i1Var.u();
                    } catch (Exception unused) {
                    }
                    SnsMethodCalculate.markEndTimeMs("showAddPicDialog", "com.tencent.mm.plugin.sns.ui.PicWidget");
                }
                SnsMethodCalculate.markEndTimeMs("selectPhoto", "com.tencent.mm.plugin.sns.ui.PicWidget");
            }
        } else {
            Intent intent = new Intent();
            intent.setClass(o7Var.f159994d, SnsUploadBrowseUI.class);
            intent.putExtra("sns_gallery_position", i16);
            intent.putExtra("sns_gallery_temp_paths", o7Var.f160086g.d());
            intent.putExtra("key_from_scene", 7);
            o7Var.f159994d.startActivityForResult(intent, 7);
        }
        SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ui.PicWidget$1");
    }
}
