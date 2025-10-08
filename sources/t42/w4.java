package t42;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ss0;
import wq4.w26;
import wq4.w46;
import wq4.zd2;

/* loaded from: classes2.dex */
public class w4 extends b52.h {

    /* renamed from: w */
    public boolean f361342w;

    /* renamed from: v */
    public final String f361341v = "Finder.FeedJumperSubtitleBubbleObserver";

    /* renamed from: x */
    public final int f361343x = 10000;

    @Override // b52.h
    public void B(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.B(holder);
        this.f361342w = false;
    }

    public final hj2.a F(Context context, FinderJumpInfo finderJumpInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        boolean z16 = false;
        int i16 = jzVar != null ? jzVar.f126830m : 0;
        if (finderJumpInfo.getBusiness_type() == 66) {
            return hj2.a.f262115e;
        }
        if (finderJumpInfo.getBusiness_type() == 82) {
            return hj2.a.f262114d;
        }
        if ((context instanceof FinderTopicTimelineUI) && i16 == 172) {
            z16 = true;
        }
        return z16 ? hj2.a.f262116f : hj2.a.f262129v;
    }

    public final w46 G(y42.l0 l0Var) {
        Object next;
        LinkedList<w26> style = l0Var.f429607a.getStyle();
        if (style == null) {
            return null;
        }
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((w26) next).getInteger(2) == 18) {
                break;
            }
        }
        w26 w26Var = (w26) next;
        if (w26Var != null) {
            return (w46) w26Var.getCustom(25);
        }
        return null;
    }

    public final void H(View view, boolean z16, String str) {
        int i16;
        boolean z17 = true;
        if (z16) {
            if (this.f361342w) {
                return;
            } else {
                this.f361342w = true;
            }
        }
        TextView textView = (TextView) view.findViewById(R.id.egg);
        TextView textView2 = (TextView) view.findViewById(R.id.egf);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.sya);
        TextView textView3 = (TextView) view.findViewById(R.id.sy_);
        if (z16) {
            textView.setText(str);
            textView3.setVisibility(0);
            linearLayout.setOrientation(1);
        } else {
            textView3.setVisibility(8);
            linearLayout.setOrientation(0);
        }
        pg pgVarA = qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        if (!oj.y() && !oj.Q() && !oj.A()) {
            z17 = false;
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z17 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        float dimensionPixelOffset = (i17 * 0.6f) - view.getContext().getResources().getDimensionPixelOffset(R.dimen.df);
        float dimensionPixelOffset2 = view.getContext().getResources().getDimensionPixelOffset(R.dimen.dv);
        float fMeasureText = textView2.getPaint().measureText(textView2.getText().toString());
        float fMeasureText2 = textView.getPaint().measureText(str);
        float fMax = (z16 ? Math.max(fMeasureText, fMeasureText2) : fMeasureText2 + fMeasureText) + dimensionPixelOffset2;
        if (!z16 || fMax <= dimensionPixelOffset) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            layoutParams.width = -2;
            linearLayout.setLayoutParams(layoutParams);
        } else {
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            layoutParams2.width = (int) dimensionPixelOffset;
            linearLayout.setLayoutParams(layoutParams2);
        }
        if (z16 || fMax < dimensionPixelOffset) {
            return;
        }
        textView.setText(TextUtils.ellipsize(str, textView.getPaint(), (dimensionPixelOffset - fMeasureText) - dimensionPixelOffset2, TextUtils.TruncateAt.END));
    }

    @Override // b52.h
    public String j() {
        return this.f361341v;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        return true;
    }

    @Override // b52.h
    public boolean n(c75.s0 holder, FinderJumpInfo info) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(info, "info");
        hj2.c cVar = hj2.c.f262138a;
        int iHashCode = holder.hashCode();
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return cVar.c(iHashCode, F(context, info));
    }

    @Override // b52.h
    public void p(BaseFinderFeed feed, c75.s0 holder, View jumpView, y42.l0 infoEx, String source) throws JSONException {
        Context context;
        FinderJumpInfo finderJumpInfo;
        ss0 ss0Var;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        w46 w46VarG = G(infoEx);
        if (w46VarG == null) {
            return;
        }
        FinderJumpInfo finderJumpInfo2 = infoEx.f429607a;
        if (!n(holder, finderJumpInfo2)) {
            C(8);
            com.tencent.mm.sdk.platformtools.m2.j(this.f361341v, "[onBindView] priority not ok", null);
            return;
        }
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        if (baseFinderFeed == null) {
            return;
        }
        Context context2 = holder.f20431e;
        String string = w46VarG.getString(1);
        String str = string == null ? "" : string;
        String string2 = w46VarG.getString(2);
        if (string2 == null) {
            string2 = "";
        }
        String string3 = w46VarG.getString(3);
        String str2 = string3 == null ? "" : string3;
        TextView textView = (TextView) jumpView.findViewById(R.id.egg);
        TextView textView2 = (TextView) jumpView.findViewById(R.id.egf);
        TextView textView3 = (TextView) jumpView.findViewById(R.id.sy_);
        WeImageView weImageView = (WeImageView) jumpView.findViewById(R.id.egc);
        String icon_url = finderJumpInfo2.getIcon_url();
        boolean z16 = icon_url == null || icon_url.length() == 0;
        Context context3 = holder.f20431e;
        if (z16) {
            weImageView.setImageResource(R.raw.finder_icon_video_playlist_fill);
            weImageView.setIconColor(context3.getColor(R.color.a7));
            context = context3;
            finderJumpInfo = finderJumpInfo2;
        } else {
            weImageView.clearColorFilter();
            weImageView.setLayerPaint(null);
            weImageView.setIconColor(0);
            oe2.p1 p1Var = oe2.p1.f319052a;
            context = context3;
            finderJumpInfo = finderJumpInfo2;
            p1Var.e().b(new oe2.z3(finderJumpInfo2.getIcon_url(), f40.f119622f), p1Var.h(oe2.o1.C)).c(weImageView);
        }
        textView.setText(str);
        textView2.setText(string2);
        textView3.setText(str2);
        textView3.setOnClickListener(new v4(this, context2, infoEx, jumpView, str2));
        H(jumpView, this.f361342w, str);
        StringBuilder sb6 = new StringBuilder();
        sb6.append((Object) textView.getText());
        sb6.append((Object) textView2.getText());
        String string4 = sb6.toString();
        kotlin.jvm.internal.o.d(context2);
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
        int integer = jzVar != null ? jzVar.J3().getInteger(5) : 0;
        fk2.x1 x1Var = fk2.x1.f230685a;
        String str3 = integer + "-14-$172-" + System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sourceid", str3);
        jSONObject.put("traceid", str3);
        oh5.l[] lVarArr = new oh5.l[4];
        zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        lVarArr[0] = new oh5.l("collection_id", ah0.v.t((object_extend == null || (ss0Var = (ss0) object_extend.getCustom(0)) == null) ? 0L : ss0Var.getLong(0)));
        lVarArr[1] = new oh5.l("bubble_text", string4);
        lVarArr[2] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
        lVarArr[3] = new oh5.l("jump_id", jSONObject.toString());
        Map mapJ = ph5.c1.j(lVarArr);
        Context context4 = context;
        fk2.x1.l(x1Var, jumpView, "feed_jumpicon", 0, 0, mapJ, null, 44, null);
        hj2.c cVar = hj2.c.f262138a;
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        cVar.e(holder, jumpView, F(context4, finderJumpInfo), false);
    }

    @Override // b52.h
    public void y(c75.s0 holder, View jumpView, y42.l0 infoEx, int i16) throws JSONException {
        w46 w46VarG;
        FinderItem feedObject;
        FinderObject feedObject2;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.y(holder, jumpView, infoEx, i16);
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        int jumpinfo_type = finderJumpInfo.getJumpinfo_type();
        NativeInfo native_info = finderJumpInfo.getNative_info();
        Integer numValueOf = native_info != null ? Integer.valueOf(native_info.getNative_type()) : null;
        if ((jumpinfo_type == 3 && ((numValueOf != null && numValueOf.intValue() == 55) || (numValueOf != null && numValueOf.intValue() == 31))) && (w46VarG = G(infoEx)) != null) {
            String string = w46VarG.getString(3);
            if (string == null) {
                string = "";
            }
            if (jumpView.getContext() instanceof FinderTopicTimelineUI) {
                return;
            }
            if (string.length() > 0) {
                BaseFinderFeed baseFinderFeed = infoEx.f429616f;
                long jB = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null) ? 0L : cl2.z.b(feedObject2);
                int i17 = i16 * 1000;
                float f16 = jB;
                float f17 = f16 > 0.0f ? i17 / f16 : 1.0f;
                if (jB - i17 < this.f361343x || f17 > 0.9d) {
                    if (!this.f361342w) {
                        y42.n nVar = y42.n.f429654a;
                        Context context = jumpView.getContext();
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("phase", 1);
                        y42.n.c(nVar, context, jumpView, infoEx, 0, null, null, jSONObject, null, 184, null);
                    }
                    String string2 = w46VarG.getString(1);
                    H(jumpView, true, string2 != null ? string2 : "");
                }
            }
        }
    }
}
