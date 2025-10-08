package com.tencent.mm.plugin.story.ui.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.StoryFriendVisitPageExposeStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import d24.d;
import di5.a;
import di5.l;
import di5.p;
import di5.q;
import g24.a0;
import i24.a2;
import i24.b2;
import i24.c2;
import i24.d2;
import i24.e2;
import i24.r1;
import i24.s1;
import i24.t1;
import i24.v1;
import i24.w1;
import i24.x1;
import i24.y1;
import i24.z1;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s14.f;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010B\u001a\u00020A\u0012\b\u0010D\u001a\u0004\u0018\u00010C\u0012\u0006\u0010E\u001a\u00020\u0013\u00a2\u0006\u0004\bF\u0010GB\u001b\b\u0016\u0012\u0006\u0010B\u001a\u00020A\u0012\b\u0010D\u001a\u0004\u0018\u00010C\u00a2\u0006\u0004\bF\u0010HR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R6\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR<\u0010%\u001a\u001c\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R0\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0015\u0018\u00010&8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R<\u00101\u001a\u001c\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010 \u001a\u0004\b/\u0010\"\"\u0004\b0\u0010$R*\u00109\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010@\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?\u00a8\u0006I"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/StoryMsgView;", "Landroid/widget/RelativeLayout;", "", "z", "Ljava/lang/String;", "getSessionId", "()Ljava/lang/String;", "setSessionId", "(Ljava/lang/String;)V", "sessionId", "Lcom/tencent/mm/plugin/story/ui/view/StoryMsgInputView;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tencent/mm/plugin/story/ui/view/StoryMsgInputView;", "getCommentInputView", "()Lcom/tencent/mm/plugin/story/ui/view/StoryMsgInputView;", "setCommentInputView", "(Lcom/tencent/mm/plugin/story/ui/view/StoryMsgInputView;)V", "commentInputView", "Lkotlin/Function2;", "", "", "Loh5/f0;", "B", "Ldi5/p;", "getOnPageSelectedCallback", "()Ldi5/p;", "setOnPageSelectedCallback", "(Ldi5/p;)V", "onPageSelectedCallback", "Lkotlin/Function3;", "", "C", "Ldi5/q;", "getOnPageScrollCallback", "()Ldi5/q;", "setOnPageScrollCallback", "(Ldi5/q;)V", "onPageScrollCallback", "Lkotlin/Function1;", "D", "Ldi5/l;", "getOnPageStateCallback", "()Ldi5/l;", "setOnPageStateCallback", "(Ldi5/l;)V", "onPageStateCallback", ExifInterface.LONGITUDE_EAST, "getOnMsgPanelStateCallback", "setOnMsgPanelStateCallback", "onMsgPanelStateCallback", "Lkotlin/Function0;", "F", "Ldi5/a;", "getOutsideClickListener", "()Ldi5/a;", "setOutsideClickListener", "(Ldi5/a;)V", "outsideClickListener", "G", "I", "getCurPosition", "()I", "setCurPosition", "(I)V", "curPosition", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class StoryMsgView extends RelativeLayout {
    public static final /* synthetic */ int H = 0;

    /* renamed from: A, reason: from kotlin metadata */
    public StoryMsgInputView commentInputView;

    /* renamed from: B, reason: from kotlin metadata */
    public p onPageSelectedCallback;

    /* renamed from: C, reason: from kotlin metadata */
    public q onPageScrollCallback;

    /* renamed from: D, reason: from kotlin metadata */
    public l onPageStateCallback;

    /* renamed from: E, reason: from kotlin metadata */
    public q onMsgPanelStateCallback;

    /* renamed from: F, reason: from kotlin metadata */
    public a outsideClickListener;

    /* renamed from: G, reason: from kotlin metadata */
    public int curPosition;

    /* renamed from: d, reason: collision with root package name */
    public final String f162121d;

    /* renamed from: e, reason: collision with root package name */
    public final float f162122e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewPager f162123f;

    /* renamed from: g, reason: collision with root package name */
    public final View f162124g;

    /* renamed from: h, reason: collision with root package name */
    public final View f162125h;

    /* renamed from: i, reason: collision with root package name */
    public final View f162126i;

    /* renamed from: m, reason: collision with root package name */
    public final View f162127m;

    /* renamed from: n, reason: collision with root package name */
    public final StoryActionView f162128n;

    /* renamed from: o, reason: collision with root package name */
    public final a0 f162129o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f162130p;

    /* renamed from: q, reason: collision with root package name */
    public z14.a f162131q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f162132r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f162133s;

    /* renamed from: t, reason: collision with root package name */
    public String f162134t;

    /* renamed from: u, reason: collision with root package name */
    public String f162135u;

    /* renamed from: v, reason: collision with root package name */
    public int f162136v;

    /* renamed from: w, reason: collision with root package name */
    public long f162137w;

    /* renamed from: x, reason: collision with root package name */
    public final LinkedHashMap f162138x;

    /* renamed from: y, reason: collision with root package name */
    public CharSequence f162139y;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public String sessionId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryMsgView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f162121d = "MicroMsg.StoryMsgView";
        float f16 = nk.b(context).y;
        this.f162122e = f16;
        lk.a(context, 3);
        this.f162130p = new ArrayList();
        this.f162134t = "";
        this.f162135u = "";
        this.f162138x = new LinkedHashMap();
        View.inflate(context, R.layout.f45539cx0, this);
        View viewFindViewById = findViewById(R.id.npc);
        o.f(viewFindViewById, "findViewById(...)");
        ViewPager viewPager = (ViewPager) viewFindViewById;
        this.f162123f = viewPager;
        View viewFindViewById2 = findViewById(R.id.f43360np3);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f162124g = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.noz);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f162125h = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.np9);
        o.f(viewFindViewById4, "findViewById(...)");
        this.commentInputView = (StoryMsgInputView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.np_);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f162126i = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.nox);
        o.f(viewFindViewById6, "findViewById(...)");
        StoryActionView storyActionView = (StoryActionView) viewFindViewById6;
        this.f162128n = storyActionView;
        View viewFindViewById7 = findViewById(R.id.noy);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f162127m = viewFindViewById7;
        ViewGroup.LayoutParams layoutParams = this.commentInputView.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = nk.c(context);
        a0 a0Var = new a0(this.f162132r, null, null, null, 14, null);
        this.f162129o = a0Var;
        viewPager.setAdapter(a0Var);
        viewPager.addOnPageChangeListener(new r1(this));
        setOnClickListener(new s1(this));
        storyActionView.setOnActionClicked(new t1(this));
        viewFindViewById7.setOnClickListener(new b2(this));
        viewFindViewById2.setOnClickListener(new c2(this));
        viewFindViewById3.setOnClickListener(new d2(this));
        a0Var.f235232m = new e2(this);
        a0Var.f235231i = new v1(this, context);
        a0Var.f235233n = new w1(this);
        a0Var.f235234o = new x1(this);
        this.commentInputView.setCommentInputCallback(new y1(this));
        viewFindViewById5.setTranslationY(f16);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById5, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryMsgView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById5.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/story/ui/view/StoryMsgView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void a() {
        this.f162126i.animate().setListener(new z1(this)).translationY(this.f162122e).start();
    }

    public final void b(int i16, boolean z16) {
        this.curPosition = i16;
        this.f162126i.animate().setListener(new a2(z16, this, i16)).translationY(0.0f).start();
    }

    public final void c() {
        String string;
        LinkedList linkedList;
        LinkedList linkedList2;
        ArrayList arrayList;
        LinkedList linkedList3;
        boolean zF = f.f351463b.f();
        String str = this.f162121d;
        if (zF && !this.f162132r && !this.f162133s) {
            m2.j(str, "post visit", null);
            this.f162133s = true;
            x14.l lVar = x14.l.f419421d;
            long j16 = this.f162137w;
            String storyOwner = this.f162135u;
            String str2 = this.sessionId;
            o.g(storyOwner, "toUsername");
            o.g(storyOwner, "storyOwner");
            m2.j(x14.l.f419425h, "postVisit: " + j16 + "  " + storyOwner + ", false", null);
            x14.a aVarI = x14.l.i(lVar, j16, storyOwner, "", false, false, str2, storyOwner, 0, 4, 128, null);
            aVarI.f419404h = true;
            z14.a aVar = this.f162131q;
            if (aVar != null && (linkedList3 = aVar.f441064j) != null) {
                linkedList3.add(aVarI);
            }
            a0 a0Var = this.f162129o;
            if (a0Var == null || (arrayList = a0Var.f235227e) == null) {
                return;
            }
            arrayList.add(aVarI);
            return;
        }
        if (!this.f162132r) {
            m2.j(str, "skip this post visit. isSelf:" + this.f162132r + " isBubbled:" + this.f162133s, null);
            return;
        }
        m2.j(str, "skip this post visit, but rpt. isSelf:" + this.f162132r + " isBubbled:" + this.f162133s, null);
        d dVar = d.f207627a;
        long j17 = this.f162137w;
        int size = 0;
        if (j17 == 0) {
            string = "";
        } else {
            String string2 = new BigInteger(Long.toBinaryString(j17), 2).toString();
            o.f(string2, "toString(...)");
            StringBuffer stringBuffer = new StringBuffer(string2);
            while (stringBuffer.length() < 25) {
                stringBuffer.insert(0, "0");
            }
            string = stringBuffer.toString();
            o.f(string, "toString(...)");
        }
        z14.a aVar2 = this.f162131q;
        int size2 = (aVar2 == null || (linkedList2 = aVar2.f441064j) == null) ? 0 : linkedList2.size();
        z14.a aVar3 = this.f162131q;
        if (aVar3 != null && (linkedList = aVar3.f441062h) != null) {
            size = linkedList.size();
        }
        StoryFriendVisitPageExposeStruct storyFriendVisitPageExposeStruct = new StoryFriendVisitPageExposeStruct();
        storyFriendVisitPageExposeStruct.f57994f = storyFriendVisitPageExposeStruct.b("StoryidStr", string, true);
        storyFriendVisitPageExposeStruct.f57992d = size2;
        storyFriendVisitPageExposeStruct.f57993e = size;
        storyFriendVisitPageExposeStruct.k();
    }

    public final void d() {
        this.f162128n.setVisibility(0);
        if (this.f162126i.getVisibility() == 0) {
            b(this.curPosition, false);
            return;
        }
        if (!this.f162132r) {
            z14.a aVar = this.f162131q;
            if (aVar != null && aVar.f441060f) {
                b(0, false);
                return;
            }
            return;
        }
        z14.a aVar2 = this.f162131q;
        if (aVar2 != null && aVar2.f441059e) {
            b(0, false);
            return;
        }
        if (aVar2 != null && aVar2.f441060f) {
            b(1, false);
        }
    }

    public final StoryMsgInputView getCommentInputView() {
        return this.commentInputView;
    }

    public final int getCurPosition() {
        return this.curPosition;
    }

    public final q getOnMsgPanelStateCallback() {
        return this.onMsgPanelStateCallback;
    }

    public final q getOnPageScrollCallback() {
        return this.onPageScrollCallback;
    }

    public final p getOnPageSelectedCallback() {
        return this.onPageSelectedCallback;
    }

    public final l getOnPageStateCallback() {
        return this.onPageStateCallback;
    }

    public final a getOutsideClickListener() {
        return this.outsideClickListener;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final void setCommentInputView(StoryMsgInputView storyMsgInputView) {
        o.g(storyMsgInputView, "<set-?>");
        this.commentInputView = storyMsgInputView;
    }

    public final void setCurPosition(int i16) {
        this.curPosition = i16;
    }

    public final void setOnMsgPanelStateCallback(q qVar) {
        this.onMsgPanelStateCallback = qVar;
    }

    public final void setOnPageScrollCallback(q qVar) {
        this.onPageScrollCallback = qVar;
    }

    public final void setOnPageSelectedCallback(p pVar) {
        this.onPageSelectedCallback = pVar;
    }

    public final void setOnPageStateCallback(l lVar) {
        this.onPageStateCallback = lVar;
    }

    public final void setOutsideClickListener(a aVar) {
        this.outsideClickListener = aVar;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoryMsgView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
