package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderMentionUpdateEvent;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.UserRelationshipTagTextView;
import com.tencent.mm.plugin.finder.view.notice.HighLightGreenBgView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.ui.MMFragmentActivity;
import fk2.p5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* renamed from: com.tencent.mm.plugin.finder.convert.do */
/* loaded from: classes2.dex */
public abstract class Cdo extends ov {

    /* renamed from: f */
    public final int f97648f;

    /* renamed from: g */
    public final xn f97649g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cdo(int i16, xn data) {
        super(i16, data);
        kotlin.jvm.internal.o.g(data, "data");
        this.f97648f = i16;
        this.f97649g = data;
    }

    public static final void p(Cdo cdo, View view, c75.s0 s0Var, gl.dd ddVar) throws JSONException {
        String username;
        cdo.getClass();
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        try {
            String string = al2VarJ3.getString(11);
            if (!(!(string == null || string.length() == 0))) {
                string = null;
            }
            JSONObject jSONObject = string != null ? new JSONObject(string) : new JSONObject("{}");
            jSONObject.put("if_thank", ddVar.field_type == 18);
            String string2 = jSONObject.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            al2VarJ3.set(11, wk5.i0.r(string2, ",", ";", false));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderMsgConvert", e16, "json exception", new Object[0]);
        }
        sf2.x1 x1Var = sf2.x1.f355650a;
        String str = ddVar.field_username;
        String str2 = "";
        String str3 = str == null ? "" : str;
        int i16 = g32.g0.f235462v;
        sf2.x1.c(x1Var, al2VarJ3, str3, 1, 0L, false, ((cdo instanceof tn) || (cdo instanceof wn)) ? 51 : 50, null, null, ddVar.field_commentId, 208, null);
        Context context2 = s0Var.f20431e;
        tw4.u7.h(context2, context2.getString(R.string.cy0));
        FinderMentionUpdateEvent finderMentionUpdateEvent = new FinderMentionUpdateEvent();
        long j16 = ddVar.field_svrMentionId;
        dl.kc kcVar = finderMentionUpdateEvent.f51651g;
        kcVar.f213408b = j16;
        kcVar.f213407a = ddVar.field_id;
        kcVar.f213410d = 2;
        kcVar.f213411e = ddVar.field_username;
        finderMentionUpdateEvent.e();
        FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
        int iF = finderMsgContract.f(ddVar);
        boolean z16 = ddVar.field_businessType == 1;
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        long j17 = 15;
        int i17 = cdo.f97649g.f99265a;
        FinderContact finderContact = ddVar.field_contact;
        if (finderContact != null && (username = finderContact.getUsername()) != null) {
            str2 = username;
        }
        fk2.f3.Mc(f3Var, context2, j17, 1L, false, iF, 4, FinderMsgContract.j(finderMsgContract, context2, i17, false, str2, ddVar, z16, false, true, false, com.tencent.mm.plugin.appbrand.jsapi.p3.CTRL_INDEX, null), 8, null);
        j42.a1.d(view);
    }

    public final void A(gl.dd finderMention, ImageView thumbView, TextView contextView) {
        kotlin.jvm.internal.o.g(finderMention, "finderMention");
        kotlin.jvm.internal.o.g(thumbView, "thumbView");
        kotlin.jvm.internal.o.g(contextView, "contextView");
        contextView.setVisibility(8);
        String strM = finderMention.M();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strM)) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.e().c(new oe2.z3(strM, f40.f119622f), thumbView, p1Var.h(oe2.o1.f319035q));
            thumbView.setVisibility(0);
            return;
        }
        thumbView.setVisibility(8);
        if (finderMention.field_mediaType == 1) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = contextView.getContext();
            String str = finderMention.field_description;
            ((w90.e) xVar).getClass();
            contextView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str));
            contextView.setVisibility(0);
        }
    }

    public final void B(c75.s0 holder, sf2.g item, String timeText) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(timeText, "timeText");
        TextView textView = (TextView) holder.n(R.id.o7z);
        if (textView != null) {
            textView.setText(timeText);
            textView.setVisibility(0);
        }
        TextView textView2 = (TextView) holder.n(R.id.o80);
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = (TextView) holder.n(R.id.qdq);
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        t(holder, item);
    }

    @Override // c75.r
    public int e() {
        return this.f97648f;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // c75.r
    /* renamed from: o */
    public void h(c75.s0 holder, sf2.g item, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        final Context context;
        String str;
        gl.dd ddVar;
        xn xnVar;
        gl.dd ddVar2;
        int i18;
        int i19;
        int i26;
        Context context2;
        int i27;
        ImageView imageView;
        int i28;
        ImageView imageView2;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        boolean z17 = list == null || list.isEmpty();
        gl.dd ddVar3 = item.f355358d;
        if (!z17) {
            for (Object obj : list) {
                if (kotlin.jvm.internal.o.b(obj, 1)) {
                    y(holder, ddVar3, 3);
                } else if (kotlin.jvm.internal.o.b(obj, 2)) {
                    if (!v(holder, item)) {
                        u(holder, ddVar3, true);
                    }
                } else if (kotlin.jvm.internal.o.b(obj, 3)) {
                    if (!v(holder, item)) {
                        u(holder, ddVar3, false);
                    }
                } else if (kotlin.jvm.internal.o.b(obj, 4)) {
                    x(holder, ddVar3);
                }
            }
            return;
        }
        boolean zD0 = ddVar3.D0();
        b32.g1 g1Var = b32.g1.f11555a;
        if (!zD0 && (imageView2 = (ImageView) holder.n(R.id.e_c)) != null) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            FinderContact finderContact = ddVar3.field_contact;
            pp2.la.a(g1Var, imageView2, finderContact != null ? finderContact.getAuthInfo() : null, 0, 4, null);
        }
        q(holder, item, i16, list);
        com.tencent.mm.sdk.platformtools.m2.j("FinderMsgConvert", "onBindViewHolder: " + getClass().getCanonicalName(), null);
        TextView textView = (TextView) holder.n(R.id.ag6);
        if (textView != null) {
            textView.setVisibility(item.f355359e ? 0 : 8);
        }
        View viewN = holder.n(R.id.rpy);
        if (viewN != null) {
            if (item.f355360f) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderMsg;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMsgConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderMsg;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setOnClickListener(yn.f99332d);
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderMsg;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMsgConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderMsg;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        boolean z18 = item.f355361g;
        Context context3 = holder.f20431e;
        if (z18) {
            item.f355361g = false;
            HighLightGreenBgView highLightGreenBgView = (HighLightGreenBgView) holder.n(R.id.p1j);
            if (highLightGreenBgView != null) {
                highLightGreenBgView.a();
                highLightGreenBgView.f124690d = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new ko2.e(highLightGreenBgView, null), 3, null);
            } else {
                ViewGroup viewGroup = (ViewGroup) holder.n(R.id.rya);
                if (viewGroup != null) {
                    kotlin.jvm.internal.o.f(context3, "getContext(...)");
                    HighLightGreenBgView highLightGreenBgView2 = new HighLightGreenBgView(context3, null);
                    highLightGreenBgView2.setId(R.id.p1j);
                    ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, 0);
                    layoutParams.f6560d = 0;
                    layoutParams.f6566g = 0;
                    layoutParams.f6568h = 0;
                    layoutParams.f6574k = 0;
                    highLightGreenBgView2.setLayoutParams(layoutParams);
                    viewGroup.addView(highLightGreenBgView2);
                    highLightGreenBgView2.a();
                    highLightGreenBgView2.f124690d = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new ko2.e(highLightGreenBgView2, null), 3, null);
                }
            }
        }
        if (ddVar3.D0()) {
            int dimensionPixelSize = context3.getResources().getDimensionPixelSize(R.dimen.df);
            int dimensionPixelSize2 = context3.getResources().getDimensionPixelSize(R.dimen.d9);
            View viewN2 = holder.n(R.id.knh);
            if (viewN2 != null) {
                viewN2.getLayoutParams().width = dimensionPixelSize;
                viewN2.getLayoutParams().height = dimensionPixelSize;
            }
            View viewN3 = holder.n(R.id.knf);
            if (viewN3 != null) {
                viewN3.getLayoutParams().width = dimensionPixelSize2;
                viewN3.getLayoutParams().height = dimensionPixelSize2;
            }
        } else {
            int dimensionPixelSize3 = context3.getResources().getDimensionPixelSize(R.dimen.df);
            View viewN4 = holder.n(R.id.a_4);
            if (viewN4 != null) {
                viewN4.getLayoutParams().width = dimensionPixelSize3;
                viewN4.getLayoutParams().height = dimensionPixelSize3;
            }
        }
        ImageView imageView3 = (ImageView) holder.n(R.id.i22);
        if (imageView3 != null && (imageView3.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams2 = imageView3.getLayoutParams();
            LinearLayout.LayoutParams layoutParams3 = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams3 != null) {
                layoutParams3.setMargins(context3.getResources().getDimensionPixelOffset(R.dimen.dr), 0, 0, 0);
            }
        }
        TextView textView2 = (TextView) holder.n(R.id.ag6);
        if (textView2 != null) {
            textView2.setTextSize(1, 14.0f);
        }
        View viewN5 = ddVar3.D0() ? holder.n(R.id.knh) : holder.n(R.id.a_4);
        xn xnVar2 = this.f97649g;
        if (viewN5 != null) {
            context = context3;
            str = "FinderMsgConvert";
            ddVar = ddVar3;
            xnVar = xnVar2;
            FinderMsgContract.f115902a.t(viewN5, item, xnVar2.f99265a, true, true, ddVar3.field_businessType == 1);
        } else {
            context = context3;
            str = "FinderMsgConvert";
            ddVar = ddVar3;
            xnVar = xnVar2;
        }
        if (viewN5 != null) {
            FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
            View view = holder.itemView;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            finderMsgContract.getClass();
            if (view != null) {
                s65.a1.h(view, new s65.n0() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract$exposedReport$1
                    @Override // s65.n0
                    public void onViewExposed(View view2, long j16, long j17, boolean z19) throws JSONException {
                        o.g(view2, "view");
                        if (z19) {
                            FinderMsgContract finderMsgContract2 = FinderMsgContract.f115902a;
                            finderMsgContract2.getClass();
                            Context context4 = context;
                            o.g(context4, "context");
                            p5.e(p5.f230556a, finderMsgContract2.i(context4, 117), "protrait", 0, null, false, 24, null);
                        }
                    }
                });
            }
        }
        if (v(holder, item)) {
            context2 = context;
            ddVar2 = ddVar;
            i18 = 0;
            i27 = 1;
            i19 = 4;
            i26 = 2;
        } else {
            TextView textView3 = (TextView) holder.n(R.id.kbq);
            if (textView3 != null) {
                com.tencent.mm.ui.sj.a(textView3);
            }
            ddVar2 = ddVar;
            i18 = 0;
            u(holder, ddVar2, false);
            UserRelationshipTagTextView userRelationshipTagTextView = (UserRelationshipTagTextView) holder.n(R.id.qct);
            if (userRelationshipTagTextView != null) {
                FinderMsgContract.f115902a.u(userRelationshipTagTextView, ddVar2, xnVar.f99265a);
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "bind holder: " + holder.hashCode() + ", refreshTime", null);
            View viewN6 = holder.n(R.id.kbq);
            ViewParent parent = viewN6 != null ? viewN6.getParent() : null;
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            String strN = com.tencent.mm.plugin.finder.assist.w2.n(context, ddVar2.field_createTime * 1000);
            if (viewGroup2 == null) {
                kotlin.jvm.internal.o.d(strN);
                B(holder, item, strN);
                context2 = context;
                i27 = 1;
                i19 = 4;
                i26 = 2;
            } else {
                kotlin.jvm.internal.o.d(strN);
                w(holder, item, strN, viewGroup2);
                i19 = 4;
                i26 = 2;
                context2 = context;
                i27 = 1;
                ((Activity) context2).findViewById(android.R.id.content).getViewTreeObserver().addOnPreDrawListener(new co(holder, this, item, strN, viewGroup2));
            }
            if (!ddVar2.D0() && (imageView = (ImageView) holder.n(R.id.e_c)) != null) {
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                FinderContact finderContact2 = ddVar2.field_contact;
                pp2.la.a(g1Var, imageView, finderContact2 != null ? finderContact2.getAuthInfo() : null, 0, 4, null);
            }
        }
        gm2.i iVarG = gm2.h.f254567a.g(ddVar2);
        TextView textView4 = (TextView) holder.n(R.id.nxa);
        if (textView4 != null) {
            bv4.m mVarC = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            if (((Boolean) a20.f118939a.x().p()).booleanValue()) {
                i28 = 3;
                if (ddVar2.field_jumpType == 3) {
                    textView4.setText(context2.getResources().getString(R.string.jyh));
                    textView4.setVisibility(i18);
                }
            } else {
                i28 = 3;
            }
            int iOrdinal = iVarG.ordinal();
            if (iOrdinal == i27) {
                textView4.setText(context2.getResources().getString(R.string.jyz));
                textView4.setVisibility(i18);
            } else if (iOrdinal == i26) {
                textView4.setText(context2.getResources().getString(R.string.jyh));
                textView4.setVisibility(i18);
            } else if (iOrdinal == i28) {
                textView4.setText(context2.getResources().getString(R.string.jyf));
                textView4.setVisibility(i18);
            } else if (iOrdinal != i19) {
                textView4.setVisibility(8);
            } else {
                textView4.setText(context2.getResources().getString(R.string.jz7));
                textView4.setVisibility(i18);
            }
        }
        x(holder, ddVar2);
        super.h(holder, item, i16, i17, z16, list);
    }

    public abstract void q(c75.s0 s0Var, sf2.g gVar, int i16, List list);

    public final void r(c75.s0 holder, gl.dd mention, int i16, boolean z16) {
        String username;
        int i17;
        int i18;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(mention, "mention");
        xn xnVar = this.f97649g;
        int i19 = xnVar.f99265a == 1 ? 14 : 15;
        FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
        int iF = finderMsgContract.f(mention);
        boolean z17 = mention.field_businessType == 1;
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        long j16 = i19;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int i26 = xnVar.f99265a;
        FinderContact finderContact = mention.field_contact;
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        fk2.f3.Mc(f3Var, context, j16, 1L, false, iF, 3, FinderMsgContract.j(finderMsgContract, context, i26, false, username, mention, z17, false, true, false, com.tencent.mm.plugin.appbrand.jsapi.p3.CTRL_INDEX, null), 8, null);
        int i27 = 2;
        int i28 = z16 ? 2 : 1;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        if (((Boolean) a20.f118939a.d1().p()).booleanValue()) {
            jm2.d1 d1Var = jm2.d1.f281081b;
            jm2.d1 d1Var2 = jm2.d1.f281081b;
            boolean z18 = !z16;
            String field_finderUserName = mention.field_finderUserName;
            kotlin.jvm.internal.o.f(field_finderUserName, "field_finderUserName");
            d1Var2.getClass();
            int i29 = mention.field_type;
            if (i29 != 1) {
                if (i29 != 2) {
                    if (i29 == 15) {
                        i18 = 3;
                    } else if (i29 != 33) {
                        com.tencent.mm.sdk.platformtools.m2.e("Finder.InteractActionMgr", "unexpected mention type with mentionID:" + mention.field_svrMentionId + " type:" + mention.field_type, null);
                    } else {
                        i18 = 5;
                    }
                    i17 = i18;
                }
                String field_username = mention.field_username;
                kotlin.jvm.internal.o.f(field_username, "field_username");
                g32.y6 y6Var = new g32.y6(z18, field_finderUserName, field_username, i17, 0, Long.valueOf(mention.field_svrMentionId), null, null, 192, null);
                y6Var.a(false);
                com.tencent.mm.plugin.finder.assist.h2.a(d1Var2.f281082a, 600L, "mentionThank_" + mention.field_svrMentionId, new jm2.x0(y6Var, al2VarJ3), null, null, 24, null);
            } else {
                i27 = 1;
            }
            i17 = i27;
            String field_username2 = mention.field_username;
            kotlin.jvm.internal.o.f(field_username2, "field_username");
            g32.y6 y6Var2 = new g32.y6(z18, field_finderUserName, field_username2, i17, 0, Long.valueOf(mention.field_svrMentionId), null, null, 192, null);
            y6Var2.a(false);
            com.tencent.mm.plugin.finder.assist.h2.a(d1Var2.f281082a, 600L, "mentionThank_" + mention.field_svrMentionId, new jm2.x0(y6Var2, al2VarJ3), null, null, 24, null);
        } else {
            jm2.d2 d2Var = jm2.d2.f281083d;
            jm2.d2 d2Var2 = jm2.d2.f281083d;
            long j17 = mention.field_svrMentionId;
            String field_finderUserName2 = mention.field_finderUserName;
            kotlin.jvm.internal.o.f(field_finderUserName2, "field_finderUserName");
            String field_username3 = mention.field_username;
            kotlin.jvm.internal.o.f(field_username3, "field_username");
            d2Var2.getClass();
            jm2.a2 a2Var = new jm2.a2(field_finderUserName2, field_username3, i28, i16, 0, al2VarJ3, null, 64, null);
            a2Var.f281066k = Long.valueOf(j17);
            d2Var2.b(a2Var);
            IEvent iEventD = a2Var.d(true);
            if (iEventD != null) {
                iEventD.e();
            }
        }
        if (z16 || xnVar.f99265a != 1) {
            return;
        }
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        finderMsgContract.a(context, 1);
    }

    public void s(c75.s0 holder, sf2.g item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
    }

    public void t(c75.s0 holder, sf2.g item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
    }

    public final void u(c75.s0 s0Var, gl.dd ddVar, boolean z16) {
        View viewN = s0Var.n(R.id.gaf);
        int i16 = this.f97649g.f99265a;
        if ((i16 != 2 && i16 != 1) || ((Number) a20.f118939a.z0().p()).intValue() == 0) {
            if (viewN == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgConvert", "refreshFollowBtnLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/autogen/table/LocalFinderMention;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMsgConvert", "refreshFollowBtnLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/autogen/table/LocalFinderMention;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (viewN == null) {
            return;
        }
        if (ddVar.D0() || !ddVar.y0()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMsgConvert", "convert: " + getClass() + ", nickname: " + ddVar.field_nickname + ", extFlag: " + ddVar.field_extFlag, null);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgConvert", "refreshFollowBtnLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/autogen/table/LocalFinderMention;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMsgConvert", "refreshFollowBtnLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/autogen/table/LocalFinderMention;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        boolean zH = b32.g.h(b32.h.f11556a, ddVar.field_username, null, false, false, 14, null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderMsgConvert", "convert: " + getClass() + ", nickname: " + ddVar.field_nickname + ", follow: " + zH + ", force: " + z16, null);
        if (zH || z16) {
            int i17 = z16 ? 4 : 8;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(Integer.valueOf(i17));
            Collections.reverse(arrayList3);
            ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgConvert", "refreshFollowBtnLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/autogen/table/LocalFinderMention;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMsgConvert", "refreshFollowBtnLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/autogen/table/LocalFinderMention;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewN, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgConvert", "refreshFollowBtnLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/autogen/table/LocalFinderMention;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMsgConvert", "refreshFollowBtnLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/autogen/table/LocalFinderMention;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setOnClickListener(new zn(this, viewN, s0Var, ddVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean v(c75.s0 r24, sf2.g r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.Cdo.v(c75.s0, sf2.g):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0061 A[PHI: r8
  0x0061: PHI (r8v11 int) = (r8v3 int), (r8v10 int), (r8v17 int) binds: [B:127:0x00cd, B:113:0x00a0, B:96:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(c75.s0 r16, sf2.g r17, java.lang.String r18, android.view.ViewGroup r19) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.Cdo.w(c75.s0, sf2.g, java.lang.String, android.view.ViewGroup):void");
    }

    public final void x(c75.s0 s0Var, gl.dd ddVar) {
        View viewFindViewById = s0Var.itemView.findViewById(R.id.rx4);
        if (viewFindViewById == null) {
            return;
        }
        if (ah0.v.y(ddVar.field_extFlag, 8192)) {
            String str = ddVar.field_silentMentionEntityId;
            if (!(str == null || str.length() == 0) && ddVar.field_isSilentMention == 1) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgConvert", "refreshSilentStatus", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/autogen/table/LocalFinderMention;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/convert/FinderMsgConvert", "refreshSilentStatus", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/autogen/table/LocalFinderMention;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMsgConvert", "refreshSilentStatus", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/autogen/table/LocalFinderMention;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/convert/FinderMsgConvert", "refreshSilentStatus", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/autogen/table/LocalFinderMention;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void y(c75.s0 r23, gl.dd r24, int r25) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.Cdo.y(c75.s0, gl.dd, int):void");
    }

    public final void z(c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.jt2);
        if (viewN != null) {
            ViewGroup.LayoutParams layoutParams = viewN.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams == null) {
                return;
            }
            marginLayoutParams.leftMargin = i16;
        }
    }
}
