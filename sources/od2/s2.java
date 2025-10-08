package od2;

import android.view.View;

/* loaded from: classes3.dex */
public final class s2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t2 f318528d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f318529e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q2 f318530f;

    public s2(t2 t2Var, int i16, q2 q2Var) {
        this.f318528d = t2Var;
        this.f318529e = i16;
        this.f318530f = q2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r7) {
        /*
            r6 = this;
            java.lang.String r0 = "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCustomGiftEditAdapter$onBindViewHolder$1"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r4.add(r7)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r6
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            r7 = 0
            od2.t2 r0 = r6.f318528d
            int r1 = r6.f318529e
            if (r1 < 0) goto L37
            java.util.LinkedList r2 = r0.v()
            int r2 = r2.size()
            if (r1 >= r2) goto L3a
            java.util.LinkedList r2 = r0.v()
            java.lang.Object r1 = r2.get(r1)
            wq4.a40 r1 = (wq4.a40) r1
            goto L3b
        L37:
            r0.getClass()
        L3a:
            r1 = r7
        L3b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "onItemClick pos:"
            r2.<init>(r3)
            int r3 = r0.f318574h
            r2.append(r3)
            java.lang.String r3 = ", new pos:"
            r2.append(r3)
            od2.q2 r3 = r6.f318530f
            int r4 = r3.getAdapterPosition()
            r2.append(r4)
            java.lang.String r4 = ",componentValue:"
            r2.append(r4)
            if (r1 != 0) goto L5f
            java.lang.String r4 = ""
            goto L60
        L5f:
            r4 = r1
        L60:
            org.json.JSONObject r4 = ah0.b0.g(r4)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = r0.f318571e
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r7)
            if (r1 == 0) goto L8f
            r7 = 0
            java.lang.String r7 = r1.getString(r7)
            if (r7 == 0) goto L8f
            int r1 = r3.getAdapterPosition()
            r0.f318574h = r1
            di5.q r2 = r0.f318575i
            if (r2 == 0) goto L8c
            wq4.a70 r3 = r0.f318572f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.invoke(r3, r7, r1)
        L8c:
            r0.notifyDataSetChanged()
        L8f:
            java.lang.String r7 = "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCustomGiftEditAdapter$onBindViewHolder$1"
            java.lang.String r0 = "android/view/View$OnClickListener"
            java.lang.String r1 = "onClick"
            java.lang.String r2 = "(Landroid/view/View;)V"
            ie0.a.h(r6, r7, r0, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: od2.s2.onClick(android.view.View):void");
    }
}
