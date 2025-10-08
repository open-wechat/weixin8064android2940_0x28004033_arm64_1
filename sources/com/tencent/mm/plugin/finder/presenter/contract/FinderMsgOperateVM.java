package com.tencent.mm.plugin.finder.presenter.contract;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bw.d0;
import bw.i1;
import bw.m1;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.plugin.finder.view.FinderCommentEditText;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;
import com.tencent.mm.plugin.finder.view.emoji.FinderEmojiPickView;
import com.tencent.mm.plugin.finder.viewmodel.component.az;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.or;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.n2;
import com.tencent.mm.ui.tools.z3;
import d05.z;
import dz0.w6;
import fk2.f3;
import g32.i4;
import gl.dd;
import gm2.b;
import gm2.d;
import gm2.h;
import ie0.a;
import j42.k;
import j42.s;
import java.util.ArrayList;
import java.util.Collections;
import k00.f;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import l00.e;
import np2.c;
import pp2.f5;
import sf2.c2;
import sf2.i3;
import sf2.j3;
import tw4.u7;
import wk5.n0;
import wq4.al2;
import wq4.es2;
import wq4.fs2;
import y45.e1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderMsgOperateVM;", "", "Companion", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMsgOperateVM {

    /* renamed from: f, reason: collision with root package name */
    public static final Companion f116050f = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    public final Context f116051a;

    /* renamed from: b, reason: collision with root package name */
    public final int f116052b;

    /* renamed from: c, reason: collision with root package name */
    public FinderCommentFooter f116053c;

    /* renamed from: d, reason: collision with root package name */
    public View f116054d;

    /* renamed from: e, reason: collision with root package name */
    public z3 f116055e;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\t\u0010\n\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderMsgOperateVM$Companion;", "", "", "BULLET_REPLY_AFTER_TIMESTAMP", "J", "", "BULLET_REPLY_TEXT_LIMIT", "I", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final int a(dd mention) {
            o.g(mention, "mention");
            if (h.f254567a.d(mention)) {
                return 1;
            }
            return mention.field_sourceType == 3 ? 2 : 0;
        }
    }

    public FinderMsgOperateVM(Context context, int i16) {
        o.g(context, "context");
        this.f116051a = context;
        this.f116052b = i16;
    }

    public static final void a(FinderMsgOperateVM finderMsgOperateVM, int i16, int i17, String str, dd ddVar) {
        finderMsgOperateVM.getClass();
        if (i16 == 0 && i17 == 0) {
            Context context = finderMsgOperateVM.f116051a;
            u7.h(context, context.getResources().getString(R.string.lot));
            if (finderMsgOperateVM.f116052b == 1) {
                FinderContact finderContact = ddVar.field_authorContact;
                if (!o.b(finderContact != null ? finderContact.getUsername() : null, c.e(context)) || o.b(ddVar.field_username, c.e(context))) {
                    return;
                }
                FinderMsgContract.f115902a.a(context, 2);
            }
        }
    }

    public final String b(String str) {
        boolean z16 = str == null || str.length() == 0;
        CharSequence text = str;
        if (z16) {
            FinderCommentFooter finderCommentFooter = this.f116053c;
            FinderCommentEditText editText = finderCommentFooter != null ? finderCommentFooter.getEditText() : null;
            text = editText != null ? editText.getText() : null;
        }
        if (text == null || text.length() == 0) {
            m2.s("CommentFooterVm", "[getCommentContent] error, originText is nullOrEmpty!", null);
            return null;
        }
        if (!(n0.q0(text).length() == 0)) {
            return k.b(text.toString());
        }
        m2.s("CommentFooterVm", "[getCommentContent] error, originText trim is nullOrEmpty!", null);
        return null;
    }

    public final void c(Long l16) {
        FinderCommentEditText editText;
        FinderCommentFooter finderCommentFooter;
        if (l16 != null && (finderCommentFooter = this.f116053c) != null) {
            long jLongValue = l16.longValue();
            FinderCommentFooter finderCommentFooter2 = this.f116053c;
            finderCommentFooter.F(jLongValue, finderCommentFooter2 != null ? finderCommentFooter2.getMentionId() : 0L);
        }
        FinderCommentFooter finderCommentFooter3 = this.f116053c;
        if (finderCommentFooter3 != null) {
            finderCommentFooter3.G(false);
        }
        FinderCommentFooter finderCommentFooter4 = this.f116053c;
        if (finderCommentFooter4 != null && (editText = finderCommentFooter4.getEditText()) != null) {
            editText.setBackListener(null);
        }
        View view = this.f116054d;
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgOperateVM$hideCommentView$1
                @Override // java.lang.Runnable
                public final void run() {
                    FinderMsgOperateVM finderMsgOperateVM = this.f116056d;
                    View view2 = finderMsgOperateVM.f116054d;
                    if (view2 != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgOperateVM$hideCommentView$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                        a.f(view2, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgOperateVM$hideCommentView$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    z3 z3Var = finderMsgOperateVM.f116055e;
                    if (z3Var != null) {
                        z3Var.d();
                    }
                    FinderCommentFooter finderCommentFooter5 = finderMsgOperateVM.f116053c;
                    FinderCommentEditText editText2 = finderCommentFooter5 != null ? finderCommentFooter5.getEditText() : null;
                    if (editText2 == null) {
                        return;
                    }
                    editText2.setText((CharSequence) null);
                }
            }, 200L);
        }
    }

    public final void d(int i16, int i17, Intent intent) {
        ArrayList<String> stringArrayListExtra;
        if (i16 == 502) {
            String str = (intent == null || (stringArrayListExtra = intent.getStringArrayListExtra("key_select_image_list")) == null) ? null : (String) ph5.n0.X(stringArrayListExtra);
            m2.j("CommentFooterVm", "image %s", str);
            FinderCommentFooter finderCommentFooter = this.f116053c;
            if (finderCommentFooter != null) {
                finderCommentFooter.w(str);
            }
        }
    }

    public final void e(boolean z16, j3 item, int i16) {
        o.g(item, "item");
        if (i16 == 0) {
            f(z16, item);
            return;
        }
        if (i16 != 1) {
            return;
        }
        h hVar = h.f254567a;
        FinderMsgOperateVM$onLike$1 finderMsgOperateVM$onLike$1 = new FinderMsgOperateVM$onLike$1(this, z16, item);
        dd mention = item.f355358d;
        o.g(mention, "mention");
        if (hVar.d(mention) && hVar.g(mention) != gm2.i.f254570d) {
            b bVarA = hVar.a(mention);
            if (bVarA != b.f254555e) {
                if (bVarA == b.f254556f) {
                    finderMsgOperateVM$onLike$1.invoke();
                    return;
                }
                return;
            }
            l lVar = new l();
            es2 es2Var = new es2();
            es2Var.f398457d = i4.f235504a.a(6989);
            es2Var.f398459f = mention.field_extInfo.getString(0);
            es2Var.f398460g = mention.field_extInfo.getString(1);
            es2Var.f398463m = z16 ? 3 : 4;
            es2Var.f398462i = mention.field_commentId;
            es2Var.f398465o = ((f) ((e) bv4.n0.c(e.class))).sa(a3.f181960a);
            es2Var.f398464n = 3;
            es2Var.f398466p = mention.field_extInfo.getByteString(5);
            es2Var.f398467q = mention.field_extInfo.getInteger(6);
            lVar.f66574a = es2Var;
            lVar.f66575b = new fs2();
            lVar.f66576c = "/cgi-bin/micromsg-bin/finderunilike";
            lVar.f66577d = 6989;
            c3.d(lVar.a(), d.f254563d, false);
        }
    }

    public final void f(boolean z16, j3 item) {
        o.g(item, "item");
        StringBuilder sb6 = new StringBuilder("[onLikeComment] isLike=");
        sb6.append(z16);
        sb6.append(" commentObj=");
        dd ddVar = item.f355358d;
        sb6.append(ddVar.field_commentId);
        m2.j("CommentFooterVm", sb6.toString(), null);
        Context context = this.f116051a;
        o.g(context, "context");
        z zVar = z.f207384a;
        boolean z17 = context instanceof AppCompatActivity;
        if (!z17) {
            throw new IllegalStateException("Check failed.".toString());
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        al2 al2VarJ3 = ((jz) zVar.a(appCompatActivity).a(jz.class)).J3();
        ld0 ld0Var = new ld0();
        ld0Var.D0().setCommentId(ddVar.field_commentId);
        h hVar = h.f254567a;
        g byteString = hVar.d(ddVar) ? ddVar.field_extInfo.getByteString(5) : null;
        int integer = hVar.d(ddVar) ? ddVar.field_extInfo.getInteger(6) : 0;
        c2 c2Var = c2.f355287a;
        long j16 = ddVar.field_objectId;
        String field_objectNonceId = ddVar.field_objectNonceId;
        o.f(field_objectNonceId, "field_objectNonceId");
        int i16 = this.f116052b;
        FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
        if (!z17) {
            throw new IllegalStateException("Check failed.".toString());
        }
        or orVar = (or) zVar.a(appCompatActivity).e(or.class);
        c2.a(c2Var, al2VarJ3, j16, field_objectNonceId, ld0Var, z16, i16, false, byteString, integer, finderMsgContract.h(orVar != null ? orVar.f127312w == 1 ? 3 : 2 : 0), null, 1024, null);
        ((f3) bv4.n0.c(f3.class)).ke(z16, ddVar.field_commentId);
    }

    public final void g(j3 j3Var, String str) {
        int i16 = this.f116052b;
        Context context = this.f116051a;
        String strD = s.d(context, i16);
        ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
        az.f125793a.c(context, strD, 1, new FinderMsgOperateVM$onReplyWithSecurityCheck$1(this, j3Var, str));
    }

    public final void h(final sf2.g msg) throws Resources.NotFoundException {
        TextView secondaryReplyBtn;
        TextView replyBtn;
        o.g(msg, "msg");
        boolean z16 = false;
        if (this.f116053c == null) {
            Context context = this.f116051a;
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            View decorView = ((Activity) context).getWindow().getDecorView();
            o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            View viewFindViewById = ad.b(this.f116051a).inflate(R.layout.dha, (ViewGroup) ((ViewGroup) decorView).findViewById(android.R.id.content)).findViewById(R.id.qd7);
            this.f116054d = viewFindViewById;
            FinderCommentFooter finderCommentFooter = viewFindViewById != null ? (FinderCommentFooter) viewFindViewById.findViewById(R.id.eat) : null;
            this.f116053c = finderCommentFooter;
            if (finderCommentFooter != null) {
                finderCommentFooter.setScene(this.f116052b);
            }
            FinderCommentFooter finderCommentFooter2 = this.f116053c;
            if (finderCommentFooter2 != null) {
                Context context2 = this.f116051a;
                o.g(context2, "context");
                z zVar = z.f207384a;
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                or orVar = (or) zVar.a((AppCompatActivity) context2).e(or.class);
                finderCommentFooter2.setCommentSource((orVar == null || orVar.f127312w != 1) ? 2 : 3);
            }
            FinderCommentFooter finderCommentFooter3 = this.f116053c;
            if (finderCommentFooter3 != null) {
                finderCommentFooter3.setBackClickListener(new FinderMsgOperateVM$initCommentFooter$1(this));
                View view = this.f116054d;
                if (view != null) {
                    view.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgOperateVM$initCommentFooter$2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            FinderCommentEditText editText;
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(view2);
                            Object[] array = arrayList.toArray();
                            arrayList.clear();
                            a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderMsgOperateVM$initCommentFooter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                            FinderMsgOperateVM finderMsgOperateVM = this.f116058d;
                            FinderCommentFooter finderCommentFooter4 = finderMsgOperateVM.f116053c;
                            finderMsgOperateVM.c((finderCommentFooter4 == null || (editText = finderCommentFooter4.getEditText()) == null) ? null : Long.valueOf(editText.getFeedId()));
                            a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgOperateVM$initCommentFooter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        }
                    });
                }
                FinderCommentFooter finderCommentFooter4 = this.f116053c;
                if (finderCommentFooter4 != null) {
                    finderCommentFooter4.setBanSwitchScene(true);
                }
                FinderCommentFooter finderCommentFooter5 = this.f116053c;
                if (finderCommentFooter5 != null) {
                    finderCommentFooter5.C(false);
                }
                FinderCommentFooter finderCommentFooter6 = this.f116053c;
                if (finderCommentFooter6 != null) {
                    FinderCommentFooter.y(finderCommentFooter6, false, false, 2, null);
                }
                Context context3 = this.f116051a;
                o.e(context3, "null cannot be cast to non-null type android.app.Activity");
                z3 z3Var = new z3((Activity) context3);
                this.f116055e = z3Var;
                z3Var.f197543b = this.f116053c;
            }
        }
        FinderCommentFooter finderCommentFooter7 = this.f116053c;
        if (finderCommentFooter7 != null) {
            finderCommentFooter7.getEditText().feedId = msg.f355358d.field_objectId;
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgOperateVM$showCommentFooter$listener$1
            /* JADX WARN: Removed duplicated region for block: B:48:0x017e  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onClick(android.view.View r28) {
                /*
                    Method dump skipped, instructions count: 530
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgOperateVM$showCommentFooter$listener$1.onClick(android.view.View):void");
            }
        };
        FinderCommentFooter finderCommentFooter8 = this.f116053c;
        if (finderCommentFooter8 != null && (replyBtn = finderCommentFooter8.getReplyBtn()) != null) {
            replyBtn.setOnClickListener(onClickListener);
        }
        FinderCommentFooter finderCommentFooter9 = this.f116053c;
        if (finderCommentFooter9 != null && (secondaryReplyBtn = finderCommentFooter9.getSecondaryReplyBtn()) != null) {
            secondaryReplyBtn.setOnClickListener(onClickListener);
        }
        FinderContact finderContact = msg.f355358d.field_contact;
        if (finderContact != null) {
            if ((finderContact.getUser_flag() & 4) != 0) {
                z16 = true;
            }
        }
        if (!z16) {
            i(msg);
            return;
        }
        String strA = n2.a("wxid_wi_1d142z0zdj03");
        if (strA == null) {
            strA = "";
        }
        String str = strA;
        final boolean zJ = b32.d.j("wxid_wi_1d142z0zdj03");
        ((d0) ((m1) bv4.n0.c(m1.class))).Fa(this.f116051a, "wxid_wi_1d142z0zdj03", 5, str, new i1() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgOperateVM$showCommentFooter$1
            @Override // bw.i1
            public void onResult(Object obj) {
                final FinderMsgOperateVM finderMsgOperateVM;
                FinderCommentFooter finderCommentFooter10;
                Boolean bool = (Boolean) obj;
                m2.j("CommentFooterVm", "privacy result " + bool, null);
                o.d(bool);
                if (!bool.booleanValue() || (finderCommentFooter10 = (finderMsgOperateVM = this.f116073a).f116053c) == null) {
                    return;
                }
                final sf2.g gVar = msg;
                finderCommentFooter10.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgOperateVM$showCommentFooter$1.1
                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        finderMsgOperateVM.i(gVar);
                    }
                }, zJ ? 0L : 300L);
            }
        });
    }

    public final void i(sf2.g msg) throws Resources.NotFoundException {
        FinderCommentEditText editText;
        o.g(msg, "msg");
        View view = this.f116054d;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgOperateVM", "showCommentView", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgOperateVM", "showCommentView", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderCommentFooter finderCommentFooter = this.f116053c;
        if (finderCommentFooter != null && (editText = finderCommentFooter.getEditText()) != null) {
            editText.setBackListener(new e1() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderMsgOperateVM$showCommentView$1
                @Override // y45.e1
                public final void a() {
                    di5.a backClickListener;
                    FinderCommentFooter finderCommentFooter2 = this.f116080a.f116053c;
                    if (finderCommentFooter2 == null || (backClickListener = finderCommentFooter2.getBackClickListener()) == null) {
                        return;
                    }
                    backClickListener.invoke();
                }
            });
        }
        z3 z3Var = this.f116055e;
        if (z3Var != null) {
            z3Var.e();
        }
        boolean z16 = msg instanceof j3;
        dd ddVar = msg.f355358d;
        if (z16) {
            FinderCommentFooter finderCommentFooter2 = this.f116053c;
            FinderEmojiPickView quickPickEmoji = finderCommentFooter2 != null ? finderCommentFooter2.getQuickPickEmoji() : null;
            if (quickPickEmoji != null) {
                quickPickEmoji.setCanShowEmoji(true);
            }
            FinderCommentFooter finderCommentFooter3 = this.f116053c;
            if (finderCommentFooter3 != null) {
                finderCommentFooter3.getSwitchClickLayout().setVisibility(0);
                ViewGroup viewGroup = finderCommentFooter3.commentEditTextContainer;
                ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.setMarginStart(0);
                }
            }
            FinderCommentFooter finderCommentFooter4 = this.f116053c;
            if (finderCommentFooter4 != null) {
                finderCommentFooter4.E();
            }
            FinderCommentFooter finderCommentFooter5 = this.f116053c;
            if (finderCommentFooter5 != null) {
                String str = ddVar.field_nickname;
                if (str == null) {
                    str = "";
                }
                FinderCommentFooter.k(finderCommentFooter5, "", R.string.f46894ba1, str, null, false, false, false, false, 208, null);
                String string = finderCommentFooter5.getResources().getString(R.string.f46513y0);
                o.f(string, "getString(...)");
                finderCommentFooter5.j(string);
            }
        } else if (msg instanceof i3) {
            FinderCommentFooter finderCommentFooter6 = this.f116053c;
            FinderEmojiPickView quickPickEmoji2 = finderCommentFooter6 != null ? finderCommentFooter6.getQuickPickEmoji() : null;
            if (quickPickEmoji2 != null) {
                quickPickEmoji2.setCanShowEmoji(false);
            }
            FinderCommentFooter finderCommentFooter7 = this.f116053c;
            if (finderCommentFooter7 != null) {
                finderCommentFooter7.getSwitchClickLayout().setVisibility(8);
                ViewGroup viewGroup2 = finderCommentFooter7.commentEditTextContainer;
                ViewGroup.LayoutParams layoutParams3 = viewGroup2 != null ? viewGroup2.getLayoutParams() : null;
                LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    layoutParams4.setMarginStart((int) finderCommentFooter7.getContext().getResources().getDimension(R.dimen.f36506cn));
                }
            }
            FinderCommentFooter finderCommentFooter8 = this.f116053c;
            if (finderCommentFooter8 != null) {
                finderCommentFooter8.setCommentTextLimit(30);
            }
            FinderCommentFooter finderCommentFooter9 = this.f116053c;
            if (finderCommentFooter9 != null) {
                finderCommentFooter9.setCommentTextLimitStart(0);
            }
            FinderCommentFooter finderCommentFooter10 = this.f116053c;
            if (finderCommentFooter10 != null) {
                FinderCommentFooter.k(finderCommentFooter10, "", R.string.o0t, "", null, true, false, false, false, 224, null);
            }
            FinderCommentFooter finderCommentFooter11 = this.f116053c;
            if (finderCommentFooter11 != null) {
                String string2 = this.f116051a.getResources().getString(R.string.f46513y0);
                o.f(string2, "getString(...)");
                finderCommentFooter11.j(string2);
            }
        } else {
            m2.s("CommentFooterVm", "showCommentView, msg type not support, msg: " + msg, null);
        }
        FinderCommentFooter finderCommentFooter12 = this.f116053c;
        if (finderCommentFooter12 != null) {
            finderCommentFooter12.setMentionExtFlag(ddVar.field_extFlag);
        }
        FinderCommentFooter finderCommentFooter13 = this.f116053c;
        if (finderCommentFooter13 != null) {
            finderCommentFooter13.setFromMention(true);
        }
        FinderCommentFooter finderCommentFooter14 = this.f116053c;
        if (finderCommentFooter14 != null) {
            finderCommentFooter14.o();
        }
        FinderCommentFooter finderCommentFooter15 = this.f116053c;
        if (finderCommentFooter15 != null) {
            finderCommentFooter15.r(true);
        }
        FinderCommentFooter finderCommentFooter16 = this.f116053c;
        FinderCommentEditText editText2 = finderCommentFooter16 != null ? finderCommentFooter16.getEditText() : null;
        if (editText2 != null) {
            editText2.setShowSoftInputOnFocus(true);
        }
        FinderCommentFooter finderCommentFooter17 = this.f116053c;
        FinderCommentEditText editText3 = finderCommentFooter17 != null ? finderCommentFooter17.getEditText() : null;
        if (editText3 != null) {
            editText3.setInputType(131073);
        }
        FinderCommentFooter finderCommentFooter18 = this.f116053c;
        if (finderCommentFooter18 != null) {
            finderCommentFooter18.D(ddVar.field_objectId, ddVar.field_svrMentionId);
        }
        FinderCommentFooter finderCommentFooter19 = this.f116053c;
        if (finderCommentFooter19 != null) {
            finderCommentFooter19.setMentionId(ddVar.field_svrMentionId);
        }
        FinderCommentFooter finderCommentFooter20 = this.f116053c;
        if (finderCommentFooter20 != null) {
            finderCommentFooter20.G(true);
        }
    }
}
