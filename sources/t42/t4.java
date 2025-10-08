package t42;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class t4 extends b52.h {

    /* renamed from: x, reason: collision with root package name */
    public static final Map f361252x = new LinkedHashMap();

    /* renamed from: v, reason: collision with root package name */
    public final String f361253v = "Finder.FeedJumperNextLiveNoticeObserver";

    /* renamed from: w, reason: collision with root package name */
    public kotlinx.coroutines.q2 f361254w;

    public static final void F(t4 t4Var, BaseFinderFeed baseFinderFeed, boolean z16) {
        t4Var.getClass();
        f361252x.put(Long.valueOf(baseFinderFeed.getFeedObject().getFeedObject().getId()), Boolean.valueOf(z16));
    }

    public final boolean G(BaseFinderFeed baseFinderFeed) {
        return kotlin.jvm.internal.o.b(((LinkedHashMap) f361252x).get(Long.valueOf(baseFinderFeed.getFeedObject().getFeedObject().getId())), Boolean.TRUE);
    }

    public final void H(View view, boolean z16) {
        TextView textView = (TextView) view.findViewById(R.id.t2r);
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.t2t);
        if (z16) {
            textView.setText(R.string.f47254nf0);
            weImageView.setVisibility(0);
        } else {
            textView.setText(R.string.ney);
            weImageView.setVisibility(8);
        }
    }

    @Override // b52.h
    public hj2.a i(FinderJumpInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        return info.getBusiness_type() == 2 ? hj2.a.f262118h : hj2.a.f262126s;
    }

    @Override // b52.h
    public String j() {
        return this.f361253v;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    @Override // b52.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p(com.tencent.mm.plugin.finder.model.BaseFinderFeed r6, c75.s0 r7, android.view.View r8, y42.l0 r9, java.lang.String r10) {
        /*
            r5 = this;
            java.lang.String r0 = "feed"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.String r0 = "jumpView"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.String r0 = "infoEx"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "source"
            kotlin.jvm.internal.o.g(r10, r0)
            super.p(r6, r7, r8, r9, r10)
            java.lang.String r7 = r5.f361253v
            java.lang.String r10 = "#onBindView"
            r0 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r7, r10, r0)
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r10 = r9.f429607a
            java.util.LinkedList r10 = r10.getStyle()
            r1 = 0
            if (r10 == 0) goto L5b
            java.util.Iterator r10 = r10.iterator()
        L31:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L4d
            java.lang.Object r2 = r10.next()
            r3 = r2
            wq4.w26 r3 = (wq4.w26) r3
            r4 = 2
            int r3 = r3.getInteger(r4)
            r4 = 37
            if (r3 != r4) goto L49
            r3 = 1
            goto L4a
        L49:
            r3 = r1
        L4a:
            if (r3 == 0) goto L31
            goto L4e
        L4d:
            r2 = r0
        L4e:
            wq4.w26 r2 = (wq4.w26) r2
            if (r2 == 0) goto L5b
            r10 = 46
            com.tencent.mm.protobuf.f r10 = r2.getCustom(r10)
            wq4.sk4 r10 = (wq4.sk4) r10
            goto L5c
        L5b:
            r10 = r0
        L5c:
            if (r10 != 0) goto L69
            r6 = 8
            r5.C(r6)
            java.lang.String r6 = "return because styleData is null"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r6, r0)
            return
        L69:
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r9 = r9.f429616f
            if (r9 == 0) goto L79
            com.tencent.mm.plugin.finder.storage.FinderItem r9 = r9.getFeedObject()
            if (r9 == 0) goto L79
            java.lang.String r9 = r9.getUserName()
            if (r9 != 0) goto L7b
        L79:
            java.lang.String r9 = ""
        L7b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "show now. wording="
            r2.<init>(r3)
            java.lang.String r3 = r10.getString(r1)
            r2.append(r3)
            java.lang.String r3 = " anchor="
            r2.append(r3)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r2, r0)
            t42.n4 r7 = new t42.n4
            r7.<init>(r9, r8)
            s65.a1.h(r8, r7)
            boolean r7 = r5.G(r6)
            r5.H(r8, r7)
            r7 = 2131306794(0x7f09292a, float:1.8231797E38)
            android.view.View r7 = r8.findViewById(r7)
            android.widget.TextView r7 = (android.widget.TextView) r7
            java.lang.String r10 = r10.getString(r1)
            r7.setText(r10)
            r7 = 2131306791(0x7f092927, float:1.8231791E38)
            android.view.View r7 = r8.findViewById(r7)
            t42.s4 r10 = new t42.s4
            r10.<init>(r5, r6, r8, r9)
            r7.setOnClickListener(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.t4.p(com.tencent.mm.plugin.finder.model.BaseFinderFeed, c75.s0, android.view.View, y42.l0, java.lang.String):void");
    }
}
