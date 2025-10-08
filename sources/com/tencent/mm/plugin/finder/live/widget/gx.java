package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.ui.MMActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.hu1;
import wq4.k52;

/* loaded from: classes3.dex */
public final class gx extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public TextView f111936m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f111937n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void N3(com.tencent.mm.plugin.finder.live.widget.gx r7, java.util.LinkedList r8, wq4.k52 r9) {
        /*
            r7.getClass()
            r0 = 8
            r1 = 0
            if (r8 == 0) goto L81
            boolean r2 = r8.isEmpty()
            r3 = 1
            r2 = r2 ^ r3
            if (r2 == 0) goto L12
            r2 = r8
            goto L13
        L12:
            r2 = r1
        L13:
            if (r2 == 0) goto L81
            boolean r2 = r2.isEmpty()
            oh5.f0 r4 = oh5.f0.f319900a
            if (r2 == 0) goto L26
            android.widget.LinearLayout r8 = r7.f111937n
            if (r8 != 0) goto L22
            goto L80
        L22:
            r8.setVisibility(r0)
            goto L80
        L26:
            android.widget.LinearLayout r2 = r7.f111937n
            r5 = 0
            if (r2 != 0) goto L2c
            goto L2f
        L2c:
            r2.setVisibility(r5)
        L2f:
            java.lang.Class<yc2.h0> r2 = yc2.h0.class
            bv4.m r2 = bv4.n0.c(r2)
            yc2.h0 r2 = (yc2.h0) r2
            r2.getClass()
            yc2.h4 r2 = yc2.h0.f433913i
            r2.getClass()
            java.lang.String r6 = ""
            r2.f433969x = r6
            android.widget.TextView r2 = r7.f111936m
            if (r2 == 0) goto L59
            java.lang.CharSequence r2 = r2.getText()
            if (r2 == 0) goto L59
            int r2 = r2.length()
            if (r2 != 0) goto L55
            r2 = r3
            goto L56
        L55:
            r2 = r5
        L56:
            if (r2 != r3) goto L59
            goto L5a
        L59:
            r3 = r5
        L5a:
            if (r3 == 0) goto L6f
            android.widget.TextView r2 = r7.f111936m
            if (r2 != 0) goto L61
            goto L6f
        L61:
            android.content.Context r3 = r7.B3()
            r5 = 2131766299(0x7f102c1b, float:1.9163784E38)
            java.lang.String r3 = r3.getString(r5)
            r2.setText(r3)
        L6f:
            if (r9 == 0) goto L74
            r7.Q3(r9)
        L74:
            android.widget.LinearLayout r9 = r7.f111937n
            if (r9 == 0) goto L81
            com.tencent.mm.plugin.finder.live.widget.fx r1 = new com.tencent.mm.plugin.finder.live.widget.fx
            r1.<init>(r7, r8)
            r9.setOnClickListener(r1)
        L80:
            r1 = r4
        L81:
            if (r1 != 0) goto L8b
            android.widget.LinearLayout r7 = r7.f111937n
            if (r7 != 0) goto L88
            goto L8b
        L88:
            r7.setVisibility(r0)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.gx.N3(com.tencent.mm.plugin.finder.live.widget.gx, java.util.LinkedList, wq4.k52):void");
    }

    public final void O3(boolean z16, LinkedList linkedList) {
        ArrayList arrayList;
        Intent intent = new Intent();
        Context contextB3 = B3();
        zp2.v0 v0Var = zp2.v0.f446720a;
        intent.setClass(contextB3, (Class) ((oh5.n) zp2.v0.f446726g).getValue());
        if (linkedList != null) {
            arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                arrayList.add(((k52) it.next()).toByteArray());
            }
        } else {
            arrayList = null;
        }
        intent.putExtra("KEY_TAG_INFO", arrayList instanceof Serializable ? arrayList : null);
        intent.putExtra("KEY_HAS_NEXT_ACTION", z16);
        MMActivity mMActivityA3 = A3();
        if (mMActivityA3 != null) {
            mMActivityA3.startActivityForResult(intent, 1003);
        }
    }

    public final boolean P3() {
        if (((zd2.l1) business(zd2.l1.class)).f443917v) {
            return true;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        if (k4Var.T1((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444362f).getValue()) || k4Var.Y1((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444362f).getValue())) {
            return true;
        }
        if (((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444366m).getValue() != null) {
            k52 k52Var = (k52) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444366m).getValue();
            String string = k52Var != null ? k52Var.getString(1) : null;
            if (!(string == null || string.length() == 0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q3(wq4.k52 r10) {
        /*
            r9 = this;
            r0 = 1
            java.lang.String r1 = r10.getString(r0)
            r2 = 0
            if (r1 == 0) goto L11
            int r1 = r1.length()
            if (r1 != 0) goto Lf
            goto L11
        Lf:
            r1 = r2
            goto L12
        L11:
            r1 = r0
        L12:
            java.lang.String r3 = ""
            java.lang.Class<yc2.h0> r4 = yc2.h0.class
            if (r1 != 0) goto Lae
            r1 = 3
            com.tencent.mm.protobuf.f r5 = r10.getCustom(r1)
            wq4.k52 r5 = (wq4.k52) r5
            r6 = 0
            if (r5 == 0) goto L27
            java.lang.String r5 = r5.getString(r0)
            goto L28
        L27:
            r5 = r6
        L28:
            if (r5 == 0) goto L33
            int r5 = r5.length()
            if (r5 != 0) goto L31
            goto L33
        L31:
            r5 = r2
            goto L34
        L33:
            r5 = r0
        L34:
            if (r5 != 0) goto Lae
            android.widget.TextView r5 = r9.f111936m
            if (r5 != 0) goto L3c
            goto Lc1
        L3c:
            com.tencent.mm.protobuf.f r7 = r10.getCustom(r1)
            wq4.k52 r7 = (wq4.k52) r7
            if (r7 == 0) goto L4c
            r8 = 4
            int r7 = r7.getInteger(r8)
            if (r7 != r0) goto L4c
            r2 = r0
        L4c:
            if (r2 == 0) goto L88
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r7 = r10.getString(r0)
            r2.append(r7)
            r7 = 45
            r2.append(r7)
            com.tencent.mm.protobuf.f r1 = r10.getCustom(r1)
            wq4.k52 r1 = (wq4.k52) r1
            if (r1 == 0) goto L6b
            java.lang.String r6 = r1.getString(r0)
        L6b:
            r2.append(r6)
            java.lang.String r1 = r2.toString()
            bv4.m r2 = bv4.n0.c(r4)
            yc2.h0 r2 = (yc2.h0) r2
            r2.getClass()
            yc2.h4 r2 = yc2.h0.f433913i
            r2.getClass()
            java.lang.String r6 = "<set-?>"
            kotlin.jvm.internal.o.g(r1, r6)
            r2.f433969x = r1
            goto Laa
        L88:
            com.tencent.mm.protobuf.f r1 = r10.getCustom(r1)
            wq4.k52 r1 = (wq4.k52) r1
            if (r1 == 0) goto L94
            java.lang.String r6 = r1.getString(r0)
        L94:
            bv4.m r1 = bv4.n0.c(r4)
            yc2.h0 r1 = (yc2.h0) r1
            r1.getClass()
            yc2.h4 r1 = yc2.h0.f433913i
            if (r6 != 0) goto La3
            r2 = r3
            goto La4
        La3:
            r2 = r6
        La4:
            r1.getClass()
            r1.f433969x = r2
            r1 = r6
        Laa:
            r5.setText(r1)
            goto Lc1
        Lae:
            android.widget.TextView r1 = r9.f111936m
            if (r1 != 0) goto Lb3
            goto Lc1
        Lb3:
            android.content.Context r2 = r9.B3()
            r5 = 2131766299(0x7f102c1b, float:1.9163784E38)
            java.lang.String r2 = r2.getString(r5)
            r1.setText(r2)
        Lc1:
            bv4.m r1 = bv4.n0.c(r4)
            yc2.h0 r1 = (yc2.h0) r1
            r1.getClass()
            yc2.h4 r1 = yc2.h0.f433913i
            java.lang.String r10 = r10.getString(r0)
            if (r10 != 0) goto Ld3
            goto Ld4
        Ld3:
            r3 = r10
        Ld4:
            r1.getClass()
            r1.f433968w = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.gx.Q3(wq4.k52):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ld2.u.p(this, null, null, new ax(this, null), 3, null);
        ld2.u.p(this, null, null, new cx(this, null), 3, null);
        ld2.u.p(this, null, null, new ex(this, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f111937n = null;
        this.f111936m = null;
    }
}
