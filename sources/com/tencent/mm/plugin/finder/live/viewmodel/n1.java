package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.kx1;
import wq4.lx1;

/* loaded from: classes.dex */
public final class n1 extends UIComponent implements yk2.a {

    /* renamed from: d */
    public final nc2.f f110810d;

    /* renamed from: e */
    public rc2.f0 f110811e;

    /* renamed from: f */
    public View f110812f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        nc2.f fVar = new nc2.f(activity);
        fVar.f309898e = this;
        this.f110810d = fVar;
    }

    public final void B3(Intent intent) throws JSONException {
        if ((intent != null ? intent.getIntExtra("KEY_PARAMS_DO_ACTION", 0) : 0) == 5) {
            C3(null);
            Intent intent2 = getContext().getIntent();
            if (intent2 != null) {
                intent2.putExtra("KEY_PARAMS_DO_ACTION", 0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C3(android.os.Bundle r14) throws org.json.JSONException {
        /*
            r13 = this;
            r0 = 0
            if (r14 == 0) goto L14
            java.lang.String r1 = "KEY_FINDER_NOTICE_ITEM"
            byte[] r1 = r14.getByteArray(r1)
            if (r1 == 0) goto L14
            wq4.lx1 r2 = new wq4.lx1
            r2.<init>()
            r2.parseFrom(r1)
            goto L15
        L14:
            r2 = r0
        L15:
            if (r14 == 0) goto L1e
            java.lang.String r1 = "KEY_FINDER_NOTICE_DELED_ID"
            java.lang.String r14 = r14.getString(r1)
            goto L1f
        L1e:
            r14 = r0
        L1f:
            oh5.f0 r1 = oh5.f0.f319900a
            nc2.f r3 = r13.f110810d
            r4 = 2
            if (r2 == 0) goto L40
            yk2.a.p(r13, r2, r0, r4, r0)
            r3.getClass()
            tb2.e r6 = r13.U2()
            if (r6 == 0) goto L40
            w62.c r5 = w62.c.f389175a
            r7 = 3
            r8 = 1
            r9 = 0
            r10 = 0
            r11 = 24
            r12 = 0
            w62.c.b(r5, r6, r7, r8, r9, r10, r11, r12)
            r2 = r1
            goto L41
        L40:
            r2 = r0
        L41:
            if (r2 != 0) goto Lc7
            if (r14 == 0) goto Lbd
            int r2 = r14.length()
            r5 = 0
            r6 = 1
            if (r2 <= 0) goto L4f
            r2 = r6
            goto L50
        L4f:
            r2 = r5
        L50:
            if (r2 == 0) goto L53
            goto L54
        L53:
            r14 = r0
        L54:
            if (r14 == 0) goto Lbd
            rc2.f0 r2 = r13.f110811e
            if (r2 == 0) goto Lb7
            r2.U(r14)
            java.util.LinkedList r2 = r3.f309897d
            if (r2 == 0) goto Lbd
            java.util.Iterator r2 = r2.iterator()
        L65:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto Lad
            java.lang.Object r7 = r2.next()
            r8 = r7
            wq4.kx1 r8 = (wq4.kx1) r8
            int r9 = r8.getInteger(r6)
            if (r9 != r6) goto La9
            wq4.rv1 r9 = new wq4.rv1
            r9.<init>()
            com.tencent.mm.protobuf.g r8 = r8.getByteString(r4)
            if (r8 == 0) goto L88
            byte[] r8 = r8.g()
            goto L89
        L88:
            r8 = r0
        L89:
            if (r8 != 0) goto L8c
            goto L9c
        L8c:
            r9.parseFrom(r8)     // Catch: java.lang.Exception -> L90
            goto L9c
        L90:
            r8 = move-exception
            java.lang.String r10 = ""
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r11 = "safeParser"
            com.tencent.mm.sdk.platformtools.m2.m(r11, r10, r8)
        L9c:
            r8 = 4
            java.lang.String r8 = r9.getString(r8)
            boolean r8 = kotlin.jvm.internal.o.b(r8, r14)
            if (r8 == 0) goto La9
            r8 = r6
            goto Laa
        La9:
            r8 = r5
        Laa:
            if (r8 == 0) goto L65
            goto Lae
        Lad:
            r7 = r0
        Lae:
            wq4.kx1 r7 = (wq4.kx1) r7
            if (r7 == 0) goto Lbd
            yk2.a.b3(r13, r7, r0, r4, r0)
            r0 = r1
            goto Lbd
        Lb7:
            java.lang.String r14 = "view"
            kotlin.jvm.internal.o.o(r14)
            throw r0
        Lbd:
            if (r0 != 0) goto Lc7
            com.tencent.mm.plugin.finder.live.viewmodel.m1 r14 = new com.tencent.mm.plugin.finder.live.viewmodel.m1
            r14.<init>(r13)
            r3.e(r14)
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.viewmodel.n1.C3(android.os.Bundle):void");
    }

    @Override // yk2.a
    public LinkedList O() {
        return this.f110810d.f309897d;
    }

    @Override // yk2.a
    public void Q(kx1 info, di5.l lVar) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f110810d.c(info, lVar);
    }

    @Override // yk2.a
    public tb2.e U2() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        return ((u) d05.z.f207384a.a(activity).a(u.class)).f110966e;
    }

    @Override // yk2.a
    public void c3(lx1 info, di5.l lVar) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f110810d.b(info, lVar);
    }

    @Override // yk2.a
    public void l2() {
        nc2.h.a(this.f110810d, null, 1, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        super.onActivityResult(i16, i17, intent);
        if (i16 != 1012) {
            if (i16 == 1013 && i17 == 1000) {
                String stringExtra = intent != null ? intent.getStringExtra("ACTIVITY_RESULT_REMOVE_NOTICE_KEY") : null;
                Bundle bundle = new Bundle();
                bundle.putString("KEY_FINDER_NOTICE_DELED_ID", stringExtra);
                C3(bundle);
                return;
            }
            return;
        }
        if (i17 == -1) {
            Bundle bundle2 = new Bundle();
            byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("KEY_FINDER_LIVE_NOTICE_INFO") : null;
            lx1 lx1Var = new lx1();
            lx1Var.set(0, 1);
            lx1Var.set(1, 1);
            lx1Var.set(2, new com.tencent.mm.protobuf.g(byteArrayExtra));
            bundle2.putByteArray("KEY_FINDER_NOTICE_ITEM", lx1Var.toByteArray());
            C3(bundle2);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View viewFindViewById = getActivity().findViewById(R.id.em7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f110812f = viewFindViewById;
        Context context = viewFindViewById.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        rc2.f0 f0Var = new rc2.f0(context);
        f0Var.Z(this, this.f110810d.f309896c, getActivity());
        this.f110811e = f0Var;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onNewIntent(Intent intent) throws JSONException {
        super.onNewIntent(intent);
        B3(intent);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws JSONException {
        B3(getContext().getIntent());
    }

    @Override // yk2.a
    public void z(Context context, kx1 item) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        this.f110810d.d(context, item);
    }

    @Override // yk2.a
    public void z0() {
        rc2.f0 f0Var = this.f110811e;
        if (f0Var != null) {
            rc2.f0.Y(f0Var, false, 1, null);
        } else {
            kotlin.jvm.internal.o.o("view");
            throw null;
        }
    }
}
