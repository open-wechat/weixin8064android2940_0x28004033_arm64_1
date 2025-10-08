package com.tencent.mm.plugin.exdevice.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.BaseAdapter;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class n3 extends BaseAdapter implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final List f94036d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f94037e;

    /* renamed from: f, reason: collision with root package name */
    public final WeakReference f94038f;

    /* renamed from: g, reason: collision with root package name */
    public final wu0.g f94039g;

    /* renamed from: h, reason: collision with root package name */
    public final View.OnClickListener f94040h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f94041i = null;

    /* renamed from: m, reason: collision with root package name */
    public volatile int f94042m = -1;

    public n3(Context context, String str) {
        this.f94038f = new WeakReference(context);
        LinkedList linkedList = new LinkedList();
        this.f94036d = linkedList;
        LayoutInflater.from(context);
        new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
        new ArrayList();
        new ArrayList();
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.drawable.f38211bi1;
        this.f94039g = fVar.a();
        this.f94040h = new j3(this);
        List listR1 = com.tencent.mm.plugin.exdevice.model.l3.ya().r1();
        linkedList.clear();
        if (((LinkedList) listR1).size() == 0) {
            return;
        }
        linkedList.addAll(listR1);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((LinkedList) this.f94036d).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (zv1.b) ((LinkedList) this.f94036d).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r22, android.view.View r23, android.view.ViewGroup r24) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.ui.n3.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ExdeviceManageDeviceUI", "scene is null.", null);
            return;
        }
        if (n1Var instanceof com.tencent.mm.plugin.exdevice.model.r2) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f94041i;
            if (r3Var != null && r3Var.isShowing()) {
                this.f94041i.dismiss();
            }
            if (i16 != 0 || i17 != 0 || this.f94042m < 0 || this.f94042m >= ((LinkedList) this.f94036d).size()) {
                return;
            }
            com.tencent.mm.sdk.platformtools.x3.h(new l3(this));
        }
    }
}
