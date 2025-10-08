package t42;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import wq4.hg;
import wq4.mj;
import wq4.w26;

/* loaded from: classes2.dex */
public final class z2 extends b52.h {
    public hg B;

    /* renamed from: w, reason: collision with root package name */
    public ViewGroup f361396w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f361397x;

    /* renamed from: y, reason: collision with root package name */
    public WeImageView f361398y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f361399z;

    /* renamed from: v, reason: collision with root package name */
    public final String f361395v = "FeedJumperBigBtnObserver";
    public final Runnable A = new x2(this);

    @Override // b52.h
    public void A(c75.s0 holder, View jumpView, y42.l0 infoEx, String source) {
        boolean z16;
        FinderItem feedObject;
        mj bizInfo;
        FinderItem feedObject2;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.A(holder, jumpView, infoEx, source);
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        if (2 == finderJumpInfo.getBusiness_type() && 7 == finderJumpInfo.getJumpinfo_type()) {
            b32.g gVar = b32.h.f11556a;
            BaseFinderFeed baseFinderFeed = infoEx.f429616f;
            String str = (baseFinderFeed == null || (feedObject2 = baseFinderFeed.getFeedObject()) == null) ? null : feedObject2.field_username;
            BaseFinderFeed baseFinderFeed2 = infoEx.f429616f;
            z16 = !b32.g.h(gVar, str, (baseFinderFeed2 == null || (feedObject = baseFinderFeed2.getFeedObject()) == null || (bizInfo = feedObject.getBizInfo()) == null) ? null : bizInfo.getString(0), false, false, 12, null);
        } else {
            z16 = true;
        }
        H(z16, true);
        this.f361399z = true;
    }

    @Override // b52.h
    public void B(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.B(holder);
        ViewGroup viewGroup = this.f361396w;
        if (viewGroup != null) {
            viewGroup.removeCallbacks(this.A);
        }
    }

    public final String F(Context context, String str, int i16) {
        if (!(str == null || str.length() == 0)) {
            return str;
        }
        String string = context.getString(i16);
        kotlin.jvm.internal.o.d(string);
        return string;
    }

    public final void G(y42.l0 l0Var, c75.s0 s0Var) {
        String string;
        String string2;
        ViewGroup viewGroup = this.f361396w;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        y42.t2 t2Var = y42.t2.f429717a;
        hg hgVar = this.B;
        boolean z16 = true;
        String str = "";
        if (hgVar == null || (string = hgVar.getString(1)) == null) {
            string = "";
        }
        hg hgVar2 = this.B;
        if (hgVar2 != null && (string2 = hgVar2.getString(0)) != null) {
            str = string2;
        }
        String strN0 = t2Var.n0(string, str);
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strK = k(strN0, F(context, l0Var.f429607a.getWording(), R.string.f47194ck4));
        TextView textView = this.f361397x;
        if (textView != null) {
            textView.setText(strK);
        }
        hg hgVar3 = this.B;
        String string3 = hgVar3 != null ? hgVar3.getString(4) : null;
        if (string3 != null && string3.length() != 0) {
            z16 = false;
        }
        if (z16) {
            WeImageView weImageView = this.f361398y;
            if (weImageView == null) {
                return;
            }
            weImageView.setVisibility(8);
            return;
        }
        WeImageView weImageView2 = this.f361398y;
        if (weImageView2 != null) {
            weImageView2.setVisibility(0);
        }
        hg hgVar4 = this.B;
        t2Var.m0(hgVar4 != null ? hgVar4.getString(4) : null, this.f361398y, null);
    }

    public final void H(boolean z16, boolean z17) {
        ViewGroup viewGroup;
        if (!z16 && !this.f361399z) {
            ViewGroup viewGroup2 = this.f361396w;
            if (viewGroup2 != null) {
                viewGroup2.setBackgroundResource(R.drawable.f38411xz);
                return;
            }
            return;
        }
        hg hgVar = this.B;
        String string = hgVar != null ? hgVar.getString(3) : null;
        if (!(string == null || string.length() == 0)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                hg hgVar2 = this.B;
                int color = Color.parseColor(hgVar2 != null ? hgVar2.getString(3) : null);
                ViewGroup viewGroup3 = this.f361396w;
                if (viewGroup3 != null) {
                    viewGroup3.setBackgroundColor(color);
                    return;
                }
                return;
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
        }
        if (!z17 || (viewGroup = this.f361396w) == null) {
            return;
        }
        viewGroup.setBackgroundResource(R.drawable.f38322vk);
    }

    public final void I(c75.s0 s0Var, boolean z16) throws Resources.NotFoundException {
        FinderJumpInfo finderJumpInfo;
        FinderJumpInfo finderJumpInfo2;
        FinderJumpInfo finderJumpInfo3;
        y42.l0 l0Var = this.f12658g;
        if ((l0Var == null || (finderJumpInfo3 = l0Var.f429607a) == null || 2 != finderJumpInfo3.getBusiness_type()) ? false : true) {
            y42.l0 l0Var2 = this.f12658g;
            if ((l0Var2 == null || (finderJumpInfo2 = l0Var2.f429607a) == null || 7 != finderJumpInfo2.getJumpinfo_type()) ? false : true) {
                if (z16) {
                    ViewGroup viewGroup = this.f361396w;
                    if (viewGroup != null && viewGroup.getVisibility() == 8) {
                        return;
                    }
                }
                int dimensionPixelSize = s0Var.f20431e.getResources().getDimensionPixelSize(R.dimen.f36543dn);
                Context context = s0Var.f20431e;
                if (z16) {
                    TextView textView = this.f361397x;
                    if (textView != null) {
                        textView.setText(R.string.f48108fw4);
                    }
                    TextView textView2 = this.f361397x;
                    if (textView2 != null) {
                        textView2.setTextColor(context.getResources().getColor(R.color.f36079u2));
                    }
                    ViewGroup viewGroup2 = this.f361396w;
                    if (viewGroup2 != null) {
                        viewGroup2.setBackground(context.getResources().getDrawable(R.drawable.f38411xz));
                    }
                    ViewGroup viewGroup3 = this.f361396w;
                    if (viewGroup3 != null) {
                        viewGroup3.postDelayed(new y2(this, dimensionPixelSize), 1000L);
                        return;
                    }
                    return;
                }
                TextView textView3 = this.f361397x;
                if (textView3 != null) {
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    y42.l0 l0Var3 = this.f12658g;
                    textView3.setText(F(context, (l0Var3 == null || (finderJumpInfo = l0Var3.f429607a) == null) ? null : finderJumpInfo.getWording(), R.string.cxd));
                }
                TextView textView4 = this.f361397x;
                if (textView4 != null) {
                    textView4.setTextColor(context.getResources().getColor(R.color.f36083u6));
                }
                ViewGroup viewGroup4 = this.f361396w;
                if (viewGroup4 == null || viewGroup4 == null) {
                    return;
                }
                viewGroup4.setVisibility(0);
            }
        }
    }

    @Override // b52.h
    public String j() {
        return this.f361395v;
    }

    @Override // b52.h
    public void o(c75.s0 holder, y42.n0 action) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(action, "action");
        int iOrdinal = action.f429655a.ordinal();
        if (iOrdinal == 0) {
            H(true, true);
        } else if (iOrdinal == 1) {
            I(holder, true);
        } else {
            if (iOrdinal != 2) {
                return;
            }
            I(holder, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35, types: [java.lang.Object] */
    @Override // b52.h
    public void p(BaseFinderFeed feed, c75.s0 holder, View jumpView, y42.l0 infoEx, String source) {
        w26 next;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        w26 w26Var = this.f12660i;
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        if (w26Var == null) {
            LinkedList<w26> style = finderJumpInfo.getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            Iterator it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = 0;
                    break;
                }
                next = it.next();
                w26 w26Var2 = (w26) next;
                if (w26Var2.getInteger(1) == infoEx.f429628r && w26Var2.getInteger(2) == 3) {
                    break;
                }
            }
            w26Var = next;
        }
        this.B = w26Var != null ? (hg) w26Var.getCustom(6) : null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f361395v, "[onBindView] hashCode:" + hashCode() + "holder: " + holder.hashCode() + " holder position: " + holder.getPosition() + " feedId=" + ah0.v.t(this.f12657f) + " showPosition=" + infoEx.f429628r + " showStyle=" + infoEx.f429629s + " businessType=" + finderJumpInfo.getBusiness_type() + " jumpType=" + finderJumpInfo.getJumpinfo_type() + " title=" + finderJumpInfo.getRecommend_reason() + '|' + finderJumpInfo.getWording() + " icon_url=" + finderJumpInfo.getIcon_url() + " ext_info=" + finderJumpInfo.getExt_info() + ' ', null);
        ViewGroup viewGroup = (ViewGroup) jumpView.findViewById(R.id.e9w);
        this.f361396w = viewGroup;
        this.f361397x = viewGroup != null ? (TextView) viewGroup.findViewById(R.id.e9v) : null;
        ViewGroup viewGroup2 = this.f361396w;
        this.f361398y = viewGroup2 != null ? (WeImageView) viewGroup2.findViewById(R.id.e9u) : null;
        if (2 != finderJumpInfo.getBusiness_type()) {
            oh5.l lVarK = jm2.m1.f281151h.k(feed.getFeedObject().getFeedObject());
            boolean zBooleanValue = ((Boolean) lVarK.f319907d).booleanValue();
            ((Boolean) lVarK.f319908e).booleanValue();
            H(zBooleanValue, false);
            G(infoEx, holder);
            return;
        }
        if (7 == finderJumpInfo.getJumpinfo_type()) {
            View viewFindViewById = holder.itemView.findViewById(R.id.f41053ee3);
            if (viewFindViewById != null) {
                viewFindViewById.setTranslationY(0.0f);
            }
            View viewFindViewById2 = holder.itemView.findViewById(R.id.g1y);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setTranslationY(0.0f);
            }
            ViewGroup viewGroup3 = this.f361396w;
            if (viewGroup3 != null) {
                viewGroup3.setTranslationY(0.0f);
            }
            WeImageView weImageView = this.f361398y;
            if (weImageView != null) {
                weImageView.setVisibility(8);
            }
            b32.g gVar = b32.h.f11556a;
            String str = feed.getFeedObject().field_username;
            mj bizInfo = feed.getFeedObject().getBizInfo();
            if (b32.g.h(gVar, str, bizInfo != null ? bizInfo.getString(0) : null, false, false, 12, null)) {
                ViewGroup viewGroup4 = this.f361396w;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(8);
                }
            } else {
                oh5.l lVarK2 = jm2.m1.f281151h.k(feed.getFeedObject().getFeedObject());
                boolean zBooleanValue2 = ((Boolean) lVarK2.f319907d).booleanValue();
                ((Boolean) lVarK2.f319908e).booleanValue();
                H(zBooleanValue2, true);
                ViewGroup viewGroup5 = this.f361396w;
                if (viewGroup5 != null) {
                    viewGroup5.setVisibility(0);
                }
                TextView textView = this.f361397x;
                Context context = holder.f20431e;
                if (textView != null) {
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    textView.setText(F(context, finderJumpInfo.getWording(), R.string.cxd));
                }
                TextView textView2 = this.f361397x;
                if (textView2 != null) {
                    textView2.setTextColor(context.getResources().getColor(R.color.f36083u6));
                }
                View viewFindViewById3 = holder.itemView.findViewById(R.id.gac);
                if (viewFindViewById3 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(4);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperBigBtnObserver", "refreshAdFollow", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/plugin/finder/feed/jumper/FinderJumpInfoEx;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/feed/component/FeedJumperBigBtnObserver", "refreshAdFollow", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/plugin/finder/feed/jumper/FinderJumpInfoEx;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                holder.itemView.requestLayout();
            }
        } else {
            oh5.l lVarK3 = jm2.m1.f281151h.k(feed.getFeedObject().getFeedObject());
            boolean zBooleanValue3 = ((Boolean) lVarK3.f319907d).booleanValue();
            ((Boolean) lVarK3.f319908e).booleanValue();
            H(zBooleanValue3, true);
            G(infoEx, holder);
        }
        ViewGroup viewGroup6 = this.f361396w;
        if (viewGroup6 != null) {
            viewGroup6.postDelayed(this.A, 5000L);
        }
    }

    @Override // b52.h
    public void q(c75.s0 holder, View jumpView, y42.l0 infoEx) {
        wl2.q qVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.q(holder, jumpView, infoEx);
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        if (finderJumpInfo.getBusiness_type() != 2 || finderJumpInfo.getJumpinfo_type() == 7) {
            return;
        }
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        wl2.w wVar = (wl2.w) zVar.a((AppCompatActivity) context).e(wl2.w.class);
        if (wVar == null || (qVar = wVar.f393450f) == null) {
            return;
        }
        qVar.a();
        qVar.b("big_btn_click");
    }
}
