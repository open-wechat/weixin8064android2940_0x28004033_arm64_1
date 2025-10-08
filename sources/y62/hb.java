package y62;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.g21;
import wq4.ng1;

/* loaded from: classes.dex */
public class hb extends d72.b implements h72.c {

    /* renamed from: m */
    public View f430813m;

    /* renamed from: n */
    public d72.c0 f430814n;

    /* renamed from: o */
    public c8 f430815o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3() {
        View viewFindViewById;
        boolean z16 = ((zd2.d4) business(zd2.d4.class)).L3().size() > 0;
        boolean z17 = ((zd2.v0) business(zd2.v0.class)).M6() && B3().getResources().getConfiguration().orientation == 1;
        com.tencent.mm.sdk.platformtools.m2.j("LiveGuideBubbleController", "[needChangeBgColor] isOnMic:" + z16 + ", supportOrientation:" + z17, null);
        if (z17 || z16) {
            View view = this.f430813m;
            viewFindViewById = view != null ? view.findViewById(R.id.rm8) : null;
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundDrawable(B3().getDrawable(R.drawable.cs_));
                return;
            }
            return;
        }
        View view2 = this.f430813m;
        viewFindViewById = view2 != null ? view2.findViewById(R.id.rm8) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundDrawable(B3().getDrawable(R.drawable.cs9));
        }
    }

    @Override // h72.c
    public void O1(l92.b micInfoData) {
        kotlin.jvm.internal.o.g(micInfoData, "micInfoData");
        N3();
    }

    public final void O3(String source, c8 targetBubble) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(targetBubble, "targetBubble");
        StringBuilder sb6 = new StringBuilder("dismiss: source=");
        sb6.append(source);
        sb6.append(", targetBubble=");
        sb6.append(targetBubble.getTag());
        sb6.append(", currentBubble=");
        c8 c8Var = this.f430815o;
        sb6.append(c8Var != null ? c8Var.getTag() : null);
        com.tencent.mm.sdk.platformtools.m2.j("LiveGuideBubbleController", sb6.toString(), null);
        c8 c8Var2 = this.f430815o;
        if (c8Var2 != null && !kotlin.jvm.internal.o.b(targetBubble, c8Var2)) {
            com.tencent.mm.sdk.platformtools.m2.s("LiveGuideBubbleController", "dismiss: error, dismiss wrong bubble", null);
            return;
        }
        View view = this.f430813m;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveBottomRightGuideBubbleController", "dismiss", "(Ljava/lang/String;Lcom/tencent/mm/plugin/finder/live/controller/IGuideBubble;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/LiveBottomRightGuideBubbleController", "dismiss", "(Ljava/lang/String;Lcom/tencent/mm/plugin/finder/live/controller/IGuideBubble;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ((h62.h) business(h62.h.class)).f259272g = 0;
        ((h62.h) business(h62.h.class)).A3(false);
        d72.c0 c0Var = this.f430814n;
        if (c0Var != null) {
            c0Var.c(8);
        }
        this.f430815o = null;
        View view2 = this.f430813m;
        View viewFindViewById = view2 != null ? view2.findViewById(R.id.rua) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(null);
        }
        View view3 = this.f430813m;
        View viewFindViewById2 = view3 != null ? view3.findViewById(R.id.rud) : null;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(null);
        }
    }

    public final WeImageView P3() {
        View view = this.f430813m;
        if (view != null) {
            return (WeImageView) view.findViewById(R.id.rub);
        }
        return null;
    }

    public final TextView Q3() {
        View view = this.f430813m;
        if (view != null) {
            return (TextView) view.findViewById(R.id.ruc);
        }
        return null;
    }

    public final TextView R3() {
        View view = this.f430813m;
        if (view != null) {
            return (TextView) view.findViewById(R.id.rue);
        }
        return null;
    }

    public final View S3(c8 targetBubble) {
        kotlin.jvm.internal.o.g(targetBubble, "targetBubble");
        if (kotlin.jvm.internal.o.b(targetBubble, this.f430815o)) {
            return this.f430813m;
        }
        return null;
    }

    public final void T3(di5.a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        View view = this.f430813m;
        View viewFindViewById = view != null ? view.findViewById(R.id.rua) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new eb(callback));
        }
    }

    public final void U3(di5.a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        View view = this.f430813m;
        View viewFindViewById = view != null ? view.findViewById(R.id.rud) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new fb(callback));
        }
    }

    public void V3(ng1 info) {
        String tag;
        kotlin.jvm.internal.o.g(info, "info");
        c8 c8Var = this.f430815o;
        if (c8Var == null || (tag = c8Var.getTag()) == null) {
            tag = "LiveGuideBubbleController";
        }
        com.tencent.mm.sdk.platformtools.m2.j(tag, "onBubbleInfoMsg: infoType=" + info.getInteger(0), null);
    }

    public final void W3(c8 targetBubble) {
        d72.c0 c0Var;
        c8 c8Var;
        kotlin.jvm.internal.o.g(targetBubble, "targetBubble");
        StringBuilder sb6 = new StringBuilder("showBubble: targetBubble=");
        sb6.append(targetBubble.getTag());
        sb6.append(", currentBubble=");
        c8 c8Var2 = this.f430815o;
        sb6.append(c8Var2 != null ? c8Var2.getTag() : null);
        com.tencent.mm.sdk.platformtools.m2.j("LiveGuideBubbleController", sb6.toString(), null);
        c8 c8Var3 = this.f430815o;
        if (c8Var3 != null && !kotlin.jvm.internal.o.b(c8Var3, targetBubble) && (c8Var = this.f430815o) != null) {
            c8Var.R2();
        }
        this.f430815o = targetBubble;
        this.f430813m = G3(R.id.rm9, R.id.rm7);
        TextView textViewQ3 = Q3();
        if (textViewQ3 != null) {
            com.tencent.mm.ui.sj.a(textViewQ3);
        }
        View view = this.f430813m;
        TextView textView = view != null ? (TextView) view.findViewById(R.id.ruf) : null;
        if (textView != null) {
            com.tencent.mm.ui.sj.a(textView);
        }
        TextView textViewR3 = R3();
        if (textViewR3 != null) {
            textViewR3.setVisibility(8);
        }
        ah0.v.T(100L, new db(this));
        View view2 = this.f430813m;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveBottomRightGuideBubbleController", "showBubble", "(Lcom/tencent/mm/plugin/finder/live/controller/IGuideBubble;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/controller/LiveBottomRightGuideBubbleController", "showBubble", "(Lcom/tencent/mm/plugin/finder/live/controller/IGuideBubble;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        h62.h hVar = (h62.h) business(h62.h.class);
        View view3 = this.f430813m;
        View viewFindViewById = view3 != null ? view3.findViewById(R.id.rm8) : null;
        hVar.f259272g = viewFindViewById != null ? viewFindViewById.getWidth() : 0;
        View view4 = this.f430813m;
        if (view4 != null) {
            d72.c0 c0Var2 = new d72.c0(view4, this);
            this.f430814n = c0Var2;
            this.f208505i = new gb(c0Var2);
        }
        if (((zd2.v0) business(zd2.v0.class)).D1 && (c0Var = this.f430814n) != null) {
            c0Var.b(8, 2);
        }
        d72.c0 c0Var3 = this.f430814n;
        if (c0Var3 != null) {
            c0Var3.c(0);
        }
        N3();
        ((h62.h) business(h62.h.class)).A3(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void X3(y62.u7 r8) {
        /*
            r7 = this;
            java.lang.String r0 = "info"
            kotlin.jvm.internal.o.g(r8, r0)
            android.view.View r0 = r7.f430813m
            r1 = 0
            if (r0 == 0) goto L14
            r2 = 2131311364(0x7f093b04, float:1.8241066E38)
            android.view.View r0 = r0.findViewById(r2)
            android.widget.TextView r0 = (android.widget.TextView) r0
            goto L15
        L14:
            r0 = r1
        L15:
            if (r0 != 0) goto L18
            goto L1d
        L18:
            java.lang.String r2 = r8.f431891a
            r0.setText(r2)
        L1d:
            oh5.f0 r0 = oh5.f0.f319900a
            r2 = 0
            java.lang.String r3 = r8.f431892b
            if (r3 == 0) goto L3a
            android.widget.TextView r4 = r7.R3()
            if (r4 != 0) goto L2b
            goto L2e
        L2b:
            r4.setVisibility(r2)
        L2e:
            android.widget.TextView r4 = r7.R3()
            if (r4 != 0) goto L35
            goto L38
        L35:
            r4.setText(r3)
        L38:
            r3 = r0
            goto L3b
        L3a:
            r3 = r1
        L3b:
            r4 = 8
            if (r3 != 0) goto L49
            android.widget.TextView r3 = r7.R3()
            if (r3 != 0) goto L46
            goto L49
        L46:
            r3.setVisibility(r4)
        L49:
            android.widget.TextView r3 = r7.Q3()
            if (r3 == 0) goto L5c
            android.content.Context r5 = r7.B3()
            int r6 = r8.f431896f
            int r5 = r5.getColor(r6)
            r3.setTextColor(r5)
        L5c:
            android.widget.TextView r3 = r7.Q3()
            if (r3 != 0) goto L63
            goto L68
        L63:
            java.lang.String r5 = r8.f431893c
            r3.setText(r5)
        L68:
            java.lang.Integer r3 = r8.f431894d
            if (r3 == 0) goto L84
            int r3 = r3.intValue()
            com.tencent.mm.ui.widget.imageview.WeImageView r5 = r7.P3()
            if (r5 != 0) goto L77
            goto L7a
        L77:
            r5.setVisibility(r2)
        L7a:
            com.tencent.mm.ui.widget.imageview.WeImageView r2 = r7.P3()
            if (r2 == 0) goto L84
            r2.setImageResource(r3)
            goto L85
        L84:
            r0 = r1
        L85:
            if (r0 != 0) goto L91
            com.tencent.mm.ui.widget.imageview.WeImageView r0 = r7.P3()
            if (r0 != 0) goto L8e
            goto L91
        L8e:
            r0.setVisibility(r4)
        L91:
            android.view.View r0 = r7.f430813m
            if (r0 == 0) goto L9c
            r1 = 2131311359(0x7f093aff, float:1.8241056E38)
            android.view.View r1 = r0.findViewById(r1)
        L9c:
            if (r1 == 0) goto La3
            int r8 = r8.f431895e
            r1.setBackgroundResource(r8)
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.hb.X3(y62.u7):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        ng1 ng1Var;
        super.onLiveMsg(g21Var);
        if (g21Var == null || (ng1Var = (ng1) g21Var.getCustom(44)) == null) {
            return;
        }
        V3(ng1Var);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f430813m = null;
        this.f430814n = null;
        this.f430815o = null;
    }
}
