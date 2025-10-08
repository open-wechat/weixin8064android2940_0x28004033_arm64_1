package en2;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m1;
import com.tencent.mm.plugin.finder.video.plugin.view.RecordTypeSelectView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b extends m1 {

    /* renamed from: f */
    public final /* synthetic */ RecordTypeSelectView f222213f;

    public b(RecordTypeSelectView recordTypeSelectView) {
        this.f222213f = recordTypeSelectView;
    }

    @Override // androidx.recyclerview.widget.m1, androidx.recyclerview.widget.o3
    public int[] c(RecyclerView.LayoutManager layoutManager, View targetView) {
        o.g(layoutManager, "layoutManager");
        o.g(targetView, "targetView");
        return super.c(layoutManager, targetView);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x003a  */
    @Override // androidx.recyclerview.widget.m1, androidx.recyclerview.widget.o3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View f(androidx.recyclerview.widget.RecyclerView.LayoutManager r7) {
        /*
            r6 = this;
            android.view.View r7 = super.f(r7)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "findSnapView "
            r0.<init>(r1)
            r1 = 0
            if (r7 == 0) goto L13
            java.lang.Object r2 = r7.getTag()
            goto L14
        L13:
            r2 = r1
        L14:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "MicroMsg.RecordTypeSelectView"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            r0 = 0
            com.tencent.mm.plugin.finder.video.plugin.view.RecordTypeSelectView r2 = r6.f222213f
            if (r7 == 0) goto L3a
            int r3 = r2.f123019f
            java.lang.Object r4 = r7.getTag()
            boolean r5 = r4 instanceof java.lang.Integer
            if (r5 != 0) goto L30
            goto L3a
        L30:
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r3 != r4) goto L3a
            r3 = 1
            goto L3b
        L3a:
            r3 = r0
        L3b:
            if (r3 != 0) goto L5f
            if (r7 == 0) goto L43
            java.lang.Object r1 = r7.getTag()
        L43:
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L4b
            int r0 = r1.intValue()
        L4b:
            r2.f123019f = r0
            di5.l r0 = r2.f123022i
            if (r0 == 0) goto L5a
            int r1 = r2.f123019f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.invoke(r1)
        L5a:
            en2.e r0 = r2.f123020g
            r0.notifyDataSetChanged()
        L5f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: en2.b.f(androidx.recyclerview.widget.RecyclerView$LayoutManager):android.view.View");
    }

    @Override // androidx.recyclerview.widget.m1, androidx.recyclerview.widget.o3
    public int g(RecyclerView.LayoutManager layoutManager, int i16, int i17) {
        return super.g(layoutManager, i16, i17);
    }
}
