package com.tencent.mm.ui.chatting.viewitems;

import android.view.MenuItem;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes7.dex */
public class zl implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ View f193210d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.storage.i8 f193211e;

    /* renamed from: f */
    public final /* synthetic */ Map f193212f;

    /* renamed from: g */
    public final /* synthetic */ String f193213g;

    /* renamed from: h */
    public final /* synthetic */ boolean f193214h;

    /* renamed from: i */
    public final /* synthetic */ boolean f193215i;

    /* renamed from: m */
    public final /* synthetic */ am f193216m;

    public zl(am amVar, View view, com.tencent.mm.storage.i8 i8Var, Map map, String str, boolean z16, boolean z17) {
        this.f193216m = amVar;
        this.f193210d = view;
        this.f193211e = i8Var;
        this.f193212f = map;
        this.f193213g = str;
        this.f193214h = z16;
        this.f193215i = z17;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        rt rtVar;
        rt rtVar2;
        menuItem.getItemId();
        int itemId = menuItem.getItemId();
        String str = this.f193213g;
        Map map = this.f193212f;
        boolean z16 = this.f193214h;
        am amVar = this.f193216m;
        if (itemId == 0) {
            if (!z16 || (rtVar = amVar.f190606d) == null) {
                return;
            }
            ChattingItemDyeingTemplate.i0(amVar.f190607e, this.f193212f, true, this.f193215i, rtVar, this.f193213g, false);
            ChattingItemDyeingTemplate.n0(amVar.f190607e, 8, map, str);
            return;
        }
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            ChattingItemDyeingTemplate.g0(amVar.f190607e, new WeakReference(amVar.f190606d), this.f193210d, this.f193211e, this.f193212f, this.f193213g);
        } else {
            if (!z16 || (rtVar2 = amVar.f190606d) == null) {
                return;
            }
            ChattingItemDyeingTemplate.i0(amVar.f190607e, this.f193212f, false, this.f193215i, rtVar2, this.f193213g, false);
            ChattingItemDyeingTemplate.n0(amVar.f190607e, 9, map, str);
        }
    }
}
