package t42;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.da;
import wq4.w26;

/* loaded from: classes2.dex */
public class u2 extends b52.h {

    /* renamed from: y, reason: collision with root package name */
    public static final s2 f361278y = new s2(null);

    /* renamed from: v, reason: collision with root package name */
    public final String f361279v = "FeedJumperAccountAroundObserver";

    /* renamed from: w, reason: collision with root package name */
    public y42.l0 f361280w;

    /* renamed from: x, reason: collision with root package name */
    public kotlinx.coroutines.q2 f361281x;

    /* JADX WARN: Removed duplicated region for block: B:60:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F(c75.s0 r14) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.u2.F(c75.s0):void");
    }

    @Override // b52.h
    public String j() {
        return this.f361279v;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        Object next;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        LinkedList<w26> style = finderJumpInfo.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((w26) next).getInteger(2) == 20) {
                break;
            }
        }
        w26 w26Var = (w26) next;
        da daVar = w26Var != null ? (da) w26Var.getCustom(27) : null;
        String string = daVar != null ? daVar.getString(0) : null;
        y42.t2 t2Var = y42.t2.f429717a;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strK = k(string, t2Var.p(context, finderJumpInfo));
        return !(strK == null || strK.length() == 0);
    }

    @Override // b52.h
    public void p(BaseFinderFeed feed, c75.s0 holder, View jumpView, y42.l0 infoEx, String source) {
        boolean z16;
        Object next;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        LinkedList<w26> style = finderJumpInfo.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            z16 = true;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((w26) next).getInteger(2) == 20) {
                    break;
                }
            }
        }
        w26 w26Var = (w26) next;
        da daVar = w26Var != null ? (da) w26Var.getCustom(27) : null;
        if (infoEx.f429616f == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f361279v, "[onBindView] hashCode:" + hashCode() + "holder: " + holder.hashCode() + " holder position: " + holder.getPosition() + " feedId=" + ah0.v.t(this.f12657f) + " showPosition=" + infoEx.f429628r + " showStyle=" + infoEx.f429629s + " businessType=" + finderJumpInfo.getBusiness_type() + " jumpType=" + finderJumpInfo.getJumpinfo_type() + " title=" + finderJumpInfo.getRecommend_reason() + '|' + finderJumpInfo.getWording() + " icon_url=" + finderJumpInfo.getIcon_url() + " ext_info=" + finderJumpInfo.getExt_info() + ' ', null);
        TextView textView = (TextView) jumpView.findViewById(R.id.eeq);
        String string = daVar != null ? daVar.getString(0) : null;
        y42.t2 t2Var = y42.t2.f429717a;
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        textView.setText(k(string, t2Var.p(context, finderJumpInfo)));
        CharSequence text = textView.getText();
        if (text != null && text.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            this.f361280w = infoEx;
        }
        F(holder);
    }
}
