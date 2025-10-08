package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderExtClinkExposeStruct;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.ui.FinderMsgFeedDetailUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedDetailUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI;
import com.tencent.mm.plugin.finder.view.FadeNeatTextView;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.plugin.finder.view.FinderInterceptLinearLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.ak2;
import wq4.al2;
import wq4.ex0;
import wq4.t92;
import wq4.td2;
import wq4.tm0;

/* loaded from: classes2.dex */
public class w5 extends c75.r {

    /* renamed from: h */
    public static final n4 f99145h = new n4(null);

    /* renamed from: i */
    public static final int f99146i = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 24);

    /* renamed from: m */
    public static final float f99147m = is4.a.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 2.0f);

    /* renamed from: n */
    public static final int f99148n;

    /* renamed from: o */
    public static final int f99149o;

    /* renamed from: p */
    public static final int f99150p;

    /* renamed from: q */
    public static final int f99151q;

    /* renamed from: r */
    public static final int f99152r;

    /* renamed from: s */
    public static final int f99153s;

    /* renamed from: t */
    public static final int f99154t;

    /* renamed from: u */
    public static final int f99155u;

    /* renamed from: v */
    public static final int f99156v;

    /* renamed from: w */
    public static Bitmap f99157w;

    /* renamed from: x */
    public static Bitmap f99158x;

    /* renamed from: y */
    public static final Drawable f99159y;

    /* renamed from: z */
    public static final Drawable f99160z;

    /* renamed from: e */
    public final com.tencent.mm.plugin.finder.feed.b7 f99161e;

    /* renamed from: f */
    public final boolean f99162f;

    /* renamed from: g */
    public long f99163g;

    static {
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.dv);
        int dimension = (int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.cn);
        f99148n = dimension;
        f99149o = (int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.cs);
        f99150p = dimension;
        f99151q = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.tu);
        is4.a.d(com.tencent.mm.sdk.platformtools.a3.f181960a, R.color.mq);
        f99152r = Color.parseColor("#DEE9FF");
        int color = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.u6);
        f99153s = color;
        f99154t = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a7);
        int color2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.m);
        f99155u = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.n1);
        f99156v = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.m);
        f99159y = com.tencent.mm.ui.gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.icons_filled_location, color2);
        f99160z = com.tencent.mm.ui.gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.icons_filled_location, color);
    }

    public w5(com.tencent.mm.plugin.finder.feed.b7 presenter, boolean z16) {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f99161e = presenter;
        this.f99162f = z16;
    }

    public static final void n(w5 w5Var, al2 al2Var, FinderItem finderItem, long j16) {
        String string;
        String string2;
        String string3;
        w5Var.getClass();
        if (nt0.kc.c() - w5Var.f99163g > 500) {
            w5Var.f99163g = nt0.kc.c();
            FinderExtClinkExposeStruct finderExtClinkExposeStruct = new FinderExtClinkExposeStruct();
            finderExtClinkExposeStruct.f53903d = finderExtClinkExposeStruct.b("Feedid", ah0.v.t(finderItem.getId()), true);
            String str = "";
            if (al2Var == null || (string = al2Var.getString(0)) == null) {
                string = "";
            }
            finderExtClinkExposeStruct.f53904e = finderExtClinkExposeStruct.b("SessionId", string, true);
            if (al2Var == null || (string2 = al2Var.getString(1)) == null) {
                string2 = "";
            }
            finderExtClinkExposeStruct.f53905f = finderExtClinkExposeStruct.b("Contextid", string2, true);
            String string4 = finderItem.getExtReading().getString(0);
            if (string4 == null) {
                string4 = "";
            }
            finderExtClinkExposeStruct.f53906g = finderExtClinkExposeStruct.b("Url", string4, true);
            finderExtClinkExposeStruct.f53907h = 1L;
            finderExtClinkExposeStruct.f53908i = j16;
            if (al2Var != null && (string3 = al2Var.getString(2)) != null) {
                str = string3;
            }
            finderExtClinkExposeStruct.f53910k = finderExtClinkExposeStruct.b("clicktabcontextid", str, true);
            finderExtClinkExposeStruct.f53911l = al2Var != null ? al2Var.getInteger(5) : 0L;
            finderExtClinkExposeStruct.f53912m = finderExtClinkExposeStruct.b("sessionBuffer", ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(finderItem.getId(), al2Var != null ? al2Var.getInteger(5) : 0), true);
            finderExtClinkExposeStruct.k();
        }
    }

    @Override // c75.r
    public View c(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        tn2.n nVar = this.f99161e.f100482o;
        if (nVar != null) {
            return nVar.f366031r;
        }
        return null;
    }

    @Override // c75.r
    public int e() {
        return R.layout.a;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderCollapsibleTextView finderCollapsibleTextView = (FinderCollapsibleTextView) holder.n(R.id.o45);
        FadeNeatTextView contentTextView = finderCollapsibleTextView.getContentTextView();
        FadeNeatTextView contentTextView2 = finderCollapsibleTextView.getContentTextView();
        Context context = holder.f20431e;
        contentTextView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w(contentTextView2, new com.tencent.mm.pluginsdk.ui.span.w0(context)));
        finderCollapsibleTextView.getContentTextView().setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_9));
        com.tencent.mm.plugin.finder.feed.b7 b7Var = this.f99161e;
        finderCollapsibleTextView.setLimitLine(b7Var.N ? Integer.MAX_VALUE : 10);
        finderCollapsibleTextView.e(false, false);
        finderCollapsibleTextView.getContentTextView().setLongClickable(true);
        finderCollapsibleTextView.getContentTextView().setOnLongClickListener(new q4(holder));
        if (b7Var.N) {
            finderCollapsibleTextView.getContentTextView().setSpacingAdd((int) context.getResources().getDimension(R.dimen.bn));
        }
        FinderInterceptLinearLayout finderInterceptLinearLayout = (FinderInterceptLinearLayout) holder.n(R.id.rrw);
        if (finderInterceptLinearLayout == null) {
            return;
        }
        finderInterceptLinearLayout.setInterceptListener(new r4(this, finderCollapsibleTextView));
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        t42.j7 j7Var = (t42.j7) zVar.a((AppCompatActivity) context).a(t42.j7.class);
        j7Var.getClass();
        j7Var.T3(holder);
    }

    public final void o(Context context, FinderItem finderItem, boolean z16) throws JSONException {
        fz fzVar;
        oh5.f0 f0Var;
        wq4.mj bizInfo;
        String sessionBuffer;
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((fk2.f3) mVarC).gf(context, finderItem.getId(), (8 & 4) != 0 ? false : true, (8 & 8) != 0 ? false : false, 1, (8 & 32) != 0 ? false : z16);
        if (finderItem.isQAFeed()) {
            if (finderItem.getUserName().length() == 0) {
                return;
            }
        }
        fz fzVar2 = jz.f126821y1;
        jz jzVarF = fzVar2.f(context);
        int i16 = jzVarF != null ? jzVarF.f126830m : 0;
        if (i16 == 1 || i16 == 8 || i16 == 120) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedCommentHeaderConvert", "checkJumpProfile: hit SOURCE_PROFILE_TIMELINE, avatar can't click.", null);
            ((Activity) context).finish();
            return;
        }
        FinderItem finderItem2 = (finderItem.getFeedObject().getFunc_flag() & 1) > 0 ? finderItem : null;
        if (finderItem2 == null || (bizInfo = finderItem2.getBizInfo()) == null) {
            fzVar = fzVar2;
            f0Var = null;
        } else {
            String string = bizInfo.getString(0);
            if (string == null) {
                string = "";
            }
            Intent intent = new Intent();
            fz.e(fzVar2, context, intent, finderItem.getId(), null, 0, 1, false, 0, 192, null);
            intent.putExtra("Contact_User", string);
            intent.putExtra("Contact_Scene", com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX);
            intent.putExtra("biz_profile_enter_from_finder", true);
            intent.putExtra("force_get_contact", true);
            intent.putExtra("key_use_new_contact_profile", true);
            intent.putExtra("finder_feed_id", finderItem.getId());
            String sessionBuffer2 = finderItem.getFeedObject().getSessionBuffer();
            if (sessionBuffer2 == null || sessionBuffer2.length() == 0) {
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                long id6 = finderItem.getId();
                fzVar = fzVar2;
                jz jzVarF2 = fzVar.f(context);
                sessionBuffer = f3Var.Md(id6, jzVarF2 != null ? jzVarF2.f126830m : 0);
            } else {
                fzVar = fzVar2;
                sessionBuffer = finderItem.getFeedObject().getSessionBuffer();
            }
            intent.putExtra("Contact_Scene_Note", sessionBuffer);
            intent.putExtra("biz_profile_tab_type", 1);
            oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            Intent intent2 = new Intent();
            intent2.putExtra("finder_username", finderItem.getUserName());
            intent2.putExtra("finder_read_feed_id", finderItem.getId());
            intent2.putExtra("finder_from_feed_id", finderItem.getId());
            if (!(context instanceof FinderShareFeedRelUI) && !(context instanceof FinderShareFeedDetailUI) && !(context instanceof FinderMsgFeedDetailUI)) {
                intent2.putExtra("KEY_FROM_TIMELINE", true);
            }
            fz.e(fzVar, context, intent2, finderItem.getId(), null, 0, 1, false, 0, 192, null);
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) zVar.a((AppCompatActivity) context).c(pp2.s8.class))).F3(finderItem.getId(), intent2);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent2);
        }
    }

    public final float p(ViewGroup viewGroup) {
        g4.w1 w1Var = new g4.w1(viewGroup);
        float measuredWidth = 0.0f;
        while (w1Var.hasNext()) {
            View view = (View) w1Var.next();
            if (view.getVisibility() != 8) {
                if (view instanceof TextView) {
                    TextView textView = (TextView) view;
                    measuredWidth += textView.getPaint().measureText(textView.getText().toString()) + textView.getPaddingStart() + textView.getPaddingEnd();
                } else {
                    measuredWidth += view.getMeasuredWidth();
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null) != null) {
                    measuredWidth += r2.leftMargin + r2.rightMargin;
                }
            }
        }
        return measuredWidth + viewGroup.getPaddingStart();
    }

    public SpannableString q(sf2.z0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        return item.E.createDescriptionFullSpan2();
    }

    public final String r(sf2.z0 z0Var) {
        String nickName;
        int func_flag = z0Var.E.getFeedObject().getFunc_flag() & 1;
        FinderItem finderItem = z0Var.E;
        if (func_flag <= 0) {
            return finderItem.getNickName();
        }
        wq4.mj bizInfo = finderItem.getBizInfo();
        if (bizInfo == null || (nickName = bizInfo.getString(1)) == null) {
            nickName = finderItem.getNickName();
        }
        kotlin.jvm.internal.o.d(nickName);
        return nickName;
    }

    public final boolean s() {
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
            return true;
        }
        ak2 ak2Var = (ak2) k12.b.f285577e.u1().d().getCustom(26);
        return ak2Var != null && ak2Var.getInteger(0) == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:584:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x070c A[LOOP:3: B:636:0x06d8->B:647:0x070c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:673:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:733:0x0a45  */
    /* JADX WARN: Removed duplicated region for block: B:786:0x071f A[EDGE_INSN: B:786:0x071f->B:649:0x071f BREAK  A[LOOP:3: B:636:0x06d8->B:647:0x070c], SYNTHETIC] */
    @Override // c75.r
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r45, sf2.z0 r46, int r47, int r48, boolean r49, java.util.List r50) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 3364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.w5.h(c75.s0, sf2.z0, int, int, boolean, java.util.List):void");
    }

    public void u(c75.s0 holder, sf2.z0 item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        n4 n4Var = f99145h;
        if (n4Var.j()) {
            View viewN = holder.n(R.id.hv);
            if (viewN == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "refreshActivity", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "refreshActivity", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        FinderItem finderItem = item.E;
        FinderObjectDesc objectDesc = finderItem.getFeedObject().getObjectDesc();
        td2 event = objectDesc != null ? objectDesc.getEvent() : null;
        if (event == null) {
            View viewN2 = holder.n(R.id.hv);
            if (viewN2 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "refreshActivity", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "refreshActivity", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(event.getString(1))) {
            View viewN3 = holder.n(R.id.hv);
            if (viewN3 == null) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "refreshActivity", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "refreshActivity", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewN4 = holder.n(R.id.hv);
        if (viewN4 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "refreshActivity", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "refreshActivity", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN5 = holder.n(R.id.hv);
        if (viewN5 != null) {
            if (!finderItem.isPostFinish() || s()) {
                viewN5.setOnClickListener(null);
            } else {
                viewN5.setOnClickListener(new s4(event, item, viewN5, holder));
            }
        }
        WeImageView weImageView = (WeImageView) holder.n(R.id.hu);
        if (weImageView != null) {
            weImageView.setIconColor(s() ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_1) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a7));
        }
        TextView textView = (TextView) holder.n(R.id.jk);
        if (textView != null) {
            StringBuilder sb6 = new StringBuilder();
            Context context = textView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            sb6.append(n4Var.d(event, context));
            sb6.append(event.getString(1));
            String string = sb6.toString();
            int color = s() ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_1) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.qk);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, string));
            textView.setTextColor(color);
        }
    }

    public final void v(c75.s0 s0Var, sf2.z0 z0Var) {
        t92 mod_feed_info;
        View viewN = s0Var.n(R.id.sx3);
        if (viewN == null) {
            return;
        }
        fk2.x1.l(fk2.x1.f230685a, viewN, "feed_modify_record", 0, 0, ph5.b1.d(new oh5.l("feed_id", ah0.v.t(z0Var.E.getId()))), null, 44, null);
        FinderObjectDesc objectDesc = z0Var.E.getFeedObject().getObjectDesc();
        if (objectDesc == null || (mod_feed_info = objectDesc.getMod_feed_info()) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedCommentHeaderConvert", "[showFeedRecordTips] modFeedInfo isNull", null);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "showFeedRecordTips", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "showFeedRecordTips", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        String string = mod_feed_info.getString(2);
        if (string == null || string.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedCommentHeaderConvert", "[showFeedRecordTips] comment_tips_wording isNullOrEmpty", null);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "showFeedRecordTips", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "showFeedRecordTips", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (((tm0) mod_feed_info.getCustom(0)) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedCommentHeaderConvert", "[showFeedRecordTips] initial_info isNull", null);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "showFeedRecordTips", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "showFeedRecordTips", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (mod_feed_info.getList(1).isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedCommentHeaderConvert", "[showFeedRecordTips] history isEmpty ", null);
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "showFeedRecordTips", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "showFeedRecordTips", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ((TextView) viewN.findViewById(R.id.sx4)).setText(mod_feed_info.getString(2));
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal5 = je0.c.f279565a;
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(viewN, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "showFeedRecordTips", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "showFeedRecordTips", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setOnClickListener(new v5(this, viewN, mod_feed_info));
    }

    public final void w(c75.s0 s0Var, FinderItem finderItem, boolean z16) {
        d05.u uVar = d05.u.f207372a;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        androidx.lifecycle.c1 c1VarA = uVar.b(context).a(t42.j7.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        t42.j7 j7Var = (t42.j7) c1VarA;
        if (t42.a7.R3(j7Var, dl2.t.f214868a.p(finderItem), s0Var, FFmpegMetadataRetriever.METADATA_KEY_COMMENT, z16, null, 16, null) == 0) {
            ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.ef1);
            if (viewGroup != null) {
                viewGroup.setPadding(0, 0, 0, 0);
            }
            View viewN = s0Var.n(R.id.eak);
            if (viewN != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "refreshFeedJumper", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "refreshFeedJumper", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        j7Var.S3(s0Var, "FinderFeedCommentBind");
        View viewN2 = s0Var.n(R.id.rl3);
        if (viewN2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "refreshPromotionInfo", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "refreshPromotionInfo", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/storage/FinderItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        androidx.lifecycle.j0 j0VarM3 = ((y42.i0) uVar.e(pp2.f5.class).a(y42.i0.class)).M3(finderItem.getId());
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) context2;
        j0VarM3.removeObservers(mMActivity);
        ah0.v.x(((y42.i0) uVar.e(pp2.f5.class).a(y42.i0.class)).M3(finderItem.getId()), mMActivity, new q5(s0Var, this, finderItem));
    }

    public void x(c75.s0 holder, sf2.z0 item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View viewN = holder.n(R.id.i2x);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "refreshLink", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "refreshLink", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ex0 extReading = item.E.getExtReading();
        if (com.tencent.mm.sdk.platformtools.x8.K0(extReading.getString(0)) || com.tencent.mm.sdk.platformtools.x8.K0(extReading.getString(1))) {
            return;
        }
        String string = extReading.getString(0);
        String string2 = extReading.getString(1);
        TextView textView = (TextView) holder.n(R.id.i36);
        holder.q(R.id.i36, string2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedCommentHeaderConvert", "link " + string + ", title " + extReading.getString(1), null);
        viewN.post(new y4(viewN, holder, textView, string2));
        WeImageView weImageView = (WeImageView) holder.n(R.id.i2w);
        int integer = extReading.getInteger(3);
        Context context = holder.f20431e;
        if (integer == 0) {
            weImageView.setImageResource(R.raw.icons_filled_link);
            weImageView.setIconColor(context.getResources().getColor(R.color.m));
        } else if (integer == 1) {
            weImageView.setImageResource(R.raw.icons_filled_finder_red_envelope);
            weImageView.setIconColor(context.getResources().getColor(R.color.n1));
        }
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        s65.a1.h(viewN, new z4(this, al2VarJ3, item));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        al2 al2Var = al2VarJ3;
        ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "refreshLink", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert", "refreshLink", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedCommentHeaderContent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (weImageView != null && s()) {
            weImageView.setIconColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_1));
        }
        if (textView != null && s()) {
            textView.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_1));
        }
        if (s()) {
            return;
        }
        textView.setOnClickListener(new a5(this, holder, item, string, al2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y(c75.s0 r17, sf2.z0 r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.w5.y(c75.s0, sf2.z0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z(c75.s0 r22, sf2.y0 r23) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.w5.z(c75.s0, sf2.y0):void");
    }
}
