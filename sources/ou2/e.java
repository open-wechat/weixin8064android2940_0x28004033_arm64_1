package ou2;

import android.database.DataSetObserver;
import com.tencent.mm.plugin.game.chatroom.view.flow.FlowView;

/* loaded from: classes12.dex */
public class e extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ FlowView f322513a;

    public e(FlowView flowView, c cVar) {
        this.f322513a = flowView;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0066  */
    @Override // android.database.DataSetObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onChanged() throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r7 = this;
            super.onChanged()
            com.tencent.mm.plugin.game.chatroom.view.flow.FlowView r0 = r7.f322513a
            ou2.a r1 = r0.f130714o
            if (r1 != 0) goto Lb
            goto L88
        Lb:
            ou2.h r1 = (ou2.h) r1
            java.util.List r1 = r1.f322516d
            r2 = 0
            if (r1 == 0) goto L17
            int r1 = r1.size()
            goto L18
        L17:
            r1 = r2
        L18:
            if (r1 != 0) goto L25
            int r1 = r0.f130713n
            if (r1 != 0) goto L20
            goto L88
        L20:
            r0.removeAllViews()
            goto L88
        L25:
            int r3 = r0.f130713n
            if (r3 != 0) goto L44
            r1 = r2
        L2a:
            ou2.a r3 = r0.f130714o
            ou2.h r3 = (ou2.h) r3
            java.util.List r3 = r3.f322516d
            if (r3 == 0) goto L37
            int r3 = r3.size()
            goto L38
        L37:
            r3 = r2
        L38:
            if (r1 >= r3) goto L88
            android.view.View r3 = r0.a(r1)
            r0.addView(r3)
            int r1 = r1 + 1
            goto L2a
        L44:
            r3 = r2
        L45:
            if (r3 >= r1) goto L7b
            int r4 = r0.f130713n
            if (r4 <= r3) goto L71
            android.view.View r4 = r0.getChildAt(r3)
            java.lang.Object r5 = r4.getTag()
            ou2.b r5 = (ou2.b) r5
            if (r5 == 0) goto L66
            ou2.a r6 = r0.f130714o
            r6.getClass()
            int r5 = r5.f322510b
            if (r5 != 0) goto L66
            ou2.a r5 = r0.f130714o
            r5.a(r3, r4, r0)
            goto L78
        L66:
            r0.removeViewAt(r3)
            android.view.View r4 = r0.a(r3)
            r0.addView(r4, r3)
            goto L78
        L71:
            android.view.View r4 = r0.a(r3)
            r0.addView(r4)
        L78:
            int r3 = r3 + 1
            goto L45
        L7b:
            int r3 = r0.f130713n
            int r3 = r3 - r1
        L7e:
            if (r2 >= r3) goto L88
            int r4 = r1 + r2
            r0.removeViewAt(r4)
            int r2 = r2 + 1
            goto L7e
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ou2.e.onChanged():void");
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        super.onInvalidated();
    }
}
