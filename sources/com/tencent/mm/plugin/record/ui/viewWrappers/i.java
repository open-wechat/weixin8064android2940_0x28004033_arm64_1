package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.content.Context;
import android.view.View;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.vfs.w6;
import dl.ba;
import java.util.ArrayList;
import vz1.d2;
import wq4.zk0;

/* loaded from: classes13.dex */
public class i implements View.OnLongClickListener {

    /* renamed from: d */
    public Context f146294d;

    /* renamed from: e */
    public rh3.b f146295e;

    /* renamed from: f */
    public d2 f146296f;

    /* renamed from: g */
    public zk0 f146297g;

    /* renamed from: h */
    public String f146298h;

    /* renamed from: i */
    public final /* synthetic */ m f146299i;

    public i(m mVar) {
        this.f146299i = mVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/record/ui/viewWrappers/ImageViewWrapper$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        if (view != null) {
            this.f146294d = view.getContext();
            rh3.b bVar = (rh3.b) view.getTag();
            this.f146295e = bVar;
            this.f146296f = bVar.f345981b;
            this.f146297g = bVar.f345980a;
        }
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 2;
        baVar.f212395f = this.f146295e.f345980a;
        favoriteOperationEvent.e();
        String str = favoriteOperationEvent.f51592h.f212474c;
        this.f146298h = str;
        if (!w6.k(str)) {
            m2.s("MicroMsg.ImageViewWrapper", "file not exists", null);
            ie0.a.i(true, this, "com/tencent/mm/plugin/record/ui/viewWrappers/ImageViewWrapper$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return true;
        }
        m mVar = this.f146299i;
        if (mVar.f146320c == null) {
            mVar.f146320c = new i1(this.f146294d, 1, false);
        }
        i1 i1Var = mVar.f146320c;
        i1Var.f198461i = new d(this);
        i1Var.f198469q = new g(this);
        i1Var.p(new h(this));
        mVar.f146320c.u();
        ie0.a.i(true, this, "com/tencent/mm/plugin/record/ui/viewWrappers/ImageViewWrapper$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
