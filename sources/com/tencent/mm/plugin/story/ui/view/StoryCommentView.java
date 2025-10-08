package com.tencent.mm.plugin.story.ui.view;

import ah0.v;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import d24.d;
import di5.a;
import di5.l;
import di5.p;
import g24.q;
import i24.a1;
import i24.b1;
import i24.c1;
import i24.d1;
import i24.e1;
import i24.f1;
import i24.h0;
import i24.h2;
import i24.j0;
import i24.k0;
import i24.l0;
import i24.m0;
import i24.n0;
import i24.o0;
import i24.q0;
import i24.s0;
import i24.t0;
import i24.u0;
import i24.v0;
import i24.x0;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Set;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rg0.j1;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\u0006\u0010\"\u001a\u00020\f\u00a2\u0006\u0004\b#\u0010$B\u001b\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u00a2\u0006\u0004\b#\u0010%R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR0\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c\u00a8\u0006&"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/view/StoryCommentView;", "Landroid/widget/RelativeLayout;", "", "", "r", "Ljava/lang/String;", "getSessionId", "()Ljava/lang/String;", "setSessionId", "(Ljava/lang/String;)V", "sessionId", "Lkotlin/Function1;", "", "Loh5/f0;", "J", "Ldi5/l;", "getStateChangeCallback", "()Ldi5/l;", "setStateChangeCallback", "(Ldi5/l;)V", "stateChangeCallback", "Lkotlin/Function0;", "", "K", "Ldi5/a;", "getOutsideClickListener", "()Ldi5/a;", "setOutsideClickListener", "(Ldi5/a;)V", "outsideClickListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class StoryCommentView extends RelativeLayout {
    public static final int[] N = {-372399, -352965, -15616, -7220480, -16268960, -15683841, -15432210, -10197008};
    public CharSequence A;
    public final LinkedHashMap B;
    public String C;
    public int D;
    public int E;
    public final LinkedHashMap F;
    public final Runnable G;
    public final h2 H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name and from kotlin metadata */
    public l stateChangeCallback;

    /* renamed from: K, reason: from kotlin metadata */
    public a outsideClickListener;
    public final p L;
    public final p M;

    /* renamed from: d, reason: collision with root package name */
    public final CommentsContainer f162067d;

    /* renamed from: e, reason: collision with root package name */
    public final RecyclerView f162068e;

    /* renamed from: f, reason: collision with root package name */
    public final q f162069f;

    /* renamed from: g, reason: collision with root package name */
    public final View f162070g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f162071h;

    /* renamed from: i, reason: collision with root package name */
    public final View f162072i;

    /* renamed from: m, reason: collision with root package name */
    public final View f162073m;

    /* renamed from: n, reason: collision with root package name */
    public final View f162074n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f162075o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f162076p;

    /* renamed from: q, reason: collision with root package name */
    public String f162077q;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public String sessionId;

    /* renamed from: s, reason: collision with root package name */
    public z14.a f162079s;

    /* renamed from: t, reason: collision with root package name */
    public long f162080t;

    /* renamed from: u, reason: collision with root package name */
    public int f162081u;

    /* renamed from: v, reason: collision with root package name */
    public int f162082v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f162083w;

    /* renamed from: x, reason: collision with root package name */
    public i24.a f162084x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f162085y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f162086z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryCommentView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f162077q = "";
        this.f162079s = new z14.a();
        this.f162081u = 2;
        this.f162082v = 2;
        this.B = new LinkedHashMap();
        this.C = "";
        this.E = -1;
        this.F = new LinkedHashMap();
        View.inflate(context, R.layout.cwc, this);
        View viewFindViewById = findViewById(R.id.f43331nl1);
        o.f(viewFindViewById, "findViewById(...)");
        CommentsContainer commentsContainer = (CommentsContainer) viewFindViewById;
        this.f162067d = commentsContainer;
        View viewFindViewById2 = findViewById(R.id.nld);
        o.f(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.f162068e = recyclerView;
        View viewFindViewById3 = findViewById(R.id.nl9);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f162070g = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.nkp);
        o.f(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        this.f162071h = textView;
        View viewFindViewById5 = findViewById(R.id.nle);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f162072i = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.nlg);
        o.f(viewFindViewById6, "findViewById(...)");
        StoryCommentBubbleView storyCommentBubbleView = (StoryCommentBubbleView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.nla);
        o.f(viewFindViewById7, "findViewById(...)");
        StoryCommentBubbleView storyCommentBubbleView2 = (StoryCommentBubbleView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.nlb);
        o.f(viewFindViewById8, "findViewById(...)");
        StoryCommentBubbleView storyCommentBubbleView3 = (StoryCommentBubbleView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.nlf);
        o.f(viewFindViewById9, "findViewById(...)");
        this.f162073m = viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.nl_);
        o.f(viewFindViewById10, "findViewById(...)");
        this.f162074n = viewFindViewById10;
        v.c(textView);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        commentsContainer.setItemClickListener(new n0(this));
        storyCommentBubbleView.setImageDrawable(gk.e(context, R.raw.icons_filled_chats, -1));
        storyCommentBubbleView3.setImageDrawable(gk.e(context, R.raw.icons_filled_chats, -1));
        q qVar = new q();
        this.f162069f = qVar;
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(qVar);
        recyclerView.setVisibility(8);
        recyclerView.setFocusable(false);
        qVar.f235277g = new o0(this);
        qVar.f235276f = new q0(this, context);
        Resources resources = getResources();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(R.drawable.bnj));
        arrayList2.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        int iB = is4.a.b(context, 48);
        o.f(Bitmap.createScaledBitmap(bitmapDecodeResource, iB, iB, true), "createScaledBitmap(...)");
        this.G = new s0(this);
        storyCommentBubbleView.setOnClickListener(new t0(this));
        storyCommentBubbleView2.setOnClickListener(new u0(this));
        storyCommentBubbleView3.setOnClickListener(new j0(this));
        h2 h2Var = new h2(this);
        this.H = h2Var;
        h2Var.f266416b = new k0(this);
        setOnClickListener(new l0(this));
        setOnLongClickListener(new m0(this));
        int iC = nk.c(context);
        m2.j("MicroMsg.StoryCommentView", "LogStory: navigationHeight " + iC, null);
        findViewById(R.id.nkl).setPadding(0, 0, 0, iC);
        this.L = new v0(this);
        this.M = new x0(this, context);
    }

    public static final void a(StoryCommentView storyCommentView, x14.a aVar) throws NoSuchAlgorithmException {
        StoryCommentInputView storyCommentInputView;
        StoryCommentInputView storyCommentInputView2;
        storyCommentView.getClass();
        x14.l.f419421d.e(aVar.f419400d, aVar.f419401e, storyCommentView.sessionId, aVar.f419398b);
        Iterator it = storyCommentView.f162079s.f441061g.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            x14.a aVar2 = (x14.a) it.next();
            int i17 = aVar2.f419401e;
            if (i17 == 0 ? x8.D0(aVar2.f419398b, aVar.f419398b) : i17 == aVar.f419401e) {
                break;
            } else {
                i16++;
            }
        }
        if (i16 != -1) {
            storyCommentView.f162079s.f441061g.remove(i16);
            CommentsContainer.d(storyCommentView.f162067d, storyCommentView.f162079s.f441061g, false, 2, null);
            LinkedList linkedList = storyCommentView.f162079s.f441061g;
            q qVar = storyCommentView.f162069f;
            qVar.v(linkedList);
            i24.a aVar3 = storyCommentView.f162084x;
            if (aVar3 != null && (storyCommentInputView2 = aVar3.f266370f) != null) {
                LinkedList storyComments = storyCommentView.f162079s.f441061g;
                o.g(storyComments, "storyComments");
                storyCommentInputView2.f162055p.v(storyComments);
            }
            i24.a aVar4 = storyCommentView.f162084x;
            if (aVar4 != null && (storyCommentInputView = aVar4.f266370f) != null) {
                storyCommentInputView.f162055p.notifyDataSetChanged();
            }
            qVar.notifyItemRemoved(i16);
        }
    }

    public static final void b(StoryCommentView storyCommentView, boolean z16) {
        if (storyCommentView.f162076p || !storyCommentView.f162075o || storyCommentView.f162083w) {
            if (z16) {
                d.f207627a.a(6);
                return;
            }
            return;
        }
        storyCommentView.f162083w = true;
        x14.l lVar = x14.l.f419421d;
        long j16 = storyCommentView.f162080t;
        String toUsername = storyCommentView.C;
        boolean z17 = !z16;
        String str = storyCommentView.sessionId;
        String storyOwner = storyCommentView.f162077q;
        o.g(toUsername, "toUsername");
        o.g(storyOwner, "storyOwner");
        m2.j(x14.l.f419425h, "postBubble: " + j16 + "  " + toUsername + ", " + z17, null);
        x14.a aVarI = x14.l.i(lVar, j16, toUsername, "", false, z17, str, storyOwner, 0, 0, 384, null);
        aVarI.f419404h = true;
        storyCommentView.f162079s.f441061g.add(aVarI);
        LinkedList linkedList = storyCommentView.f162079s.f441061g;
        CommentsContainer commentsContainer = storyCommentView.f162067d;
        CommentsContainer.d(commentsContainer, linkedList, false, 2, null);
        commentsContainer.b();
        if (z16) {
            d.f207627a.a(5);
        } else {
            d.f207627a.a(7);
        }
    }

    public static final void c(StoryCommentView storyCommentView) {
        StoryCommentInputView storyCommentInputView;
        LinkedHashMap linkedHashMap = storyCommentView.B;
        String str = storyCommentView.C;
        i24.a aVar = storyCommentView.f162084x;
        linkedHashMap.put(str, (aVar == null || (storyCommentInputView = aVar.f266370f) == null) ? null : storyCommentInputView.getContent());
        if (linkedHashMap.size() > 3) {
            Set setKeySet = linkedHashMap.keySet();
            o.f(setKeySet, "<get-keys>(...)");
            String str2 = (String) ph5.n0.W(setKeySet);
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMap.remove(str2);
        }
    }

    public void d() {
        this.f162067d.a();
        View view = this.f162072i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void e() {
        View view = this.f162072i;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i16 = this.f162082v;
        if (i16 != 2) {
            if (i16 == 3) {
                f(3);
                RecyclerView.LayoutManager layoutManager = this.f162068e.getLayoutManager();
                if (layoutManager != null) {
                    int size = this.f162079s.f441061g.size() - 1;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(Integer.valueOf(size));
                    Collections.reverse(arrayList2);
                    ie0.a.d(layoutManager, arrayList2.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "show", "()V", "Undefined", "scrollToPosition", "(I)V");
                    layoutManager.scrollToPosition(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(layoutManager, "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "show", "()V", "Undefined", "scrollToPosition", "(I)V");
                    return;
                }
                return;
            }
            return;
        }
        if (this.f162072i.getVisibility() == 0 && this.f162081u == 2) {
            CommentsContainer commentsContainer = this.f162067d;
            if (commentsContainer.isPause) {
                this.f162079s.f441058d = false;
                commentsContainer.c();
                if (this.f162076p || !this.f162075o) {
                    return;
                }
                r2 r2VarD = j1.u().d();
                y2 y2Var = y2.USERINFO_STORY_BUBBLE_COUNT_INT;
                int iR = r2VarD.r(y2Var, 0);
                if (iR < 3) {
                    j1.u().d().x(y2Var, Integer.valueOf(iR + 1));
                    TextView textView = this.f162071h;
                    textView.animate().cancel();
                    textView.setVisibility(0);
                    textView.animate().alpha(1.0f).start();
                    Runnable runnable = this.G;
                    x3.l(runnable);
                    x3.i(runnable, 3000L);
                }
            }
        }
    }

    public void f(int i16) {
        StoryCommentInputView storyCommentInputView;
        StoryCommentInputView storyCommentInputView2;
        StoryCommentInputView storyCommentInputView3;
        StoryCommentInputView storyCommentInputView4;
        StoryCommentInputView storyCommentInputView5;
        StoryCommentInputView storyCommentInputView6;
        StoryCommentInputView storyCommentInputView7;
        StoryCommentInputView storyCommentInputView8;
        StoryCommentInputView storyCommentInputView9;
        StoryCommentInputView storyCommentInputView10;
        StringBuilder sb6 = new StringBuilder("switchState ");
        sb6.append(i16);
        sb6.append(' ');
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.StoryCommentView", sb6.toString(), null);
        if (this.f162081u == i16) {
            return;
        }
        this.f162081u = i16;
        this.f162082v = i16;
        p pVar = this.M;
        p pVar2 = this.L;
        q qVar = this.f162069f;
        RecyclerView recyclerView = this.f162068e;
        CommentsContainer commentsContainer = this.f162067d;
        if (i16 != 1) {
            View view = this.f162070g;
            if (i16 == 2) {
                this.C = this.f162077q;
                this.D = 0;
                if (this.f162076p) {
                    View view2 = this.f162073m;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "switchState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "switchState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view3 = this.f162074n;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "switchState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "switchState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    View view4 = this.f162073m;
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "switchState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "switchState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view5 = this.f162074n;
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(0);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "switchState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "switchState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                view.animate().cancel();
                view.animate().alpha(0.0f).start();
                recyclerView.animate().alpha(0.0f).withEndAction(new d1(this)).start();
                commentsContainer.animate().cancel();
                commentsContainer.setVisibility(0);
                commentsContainer.setAlpha(1.0f);
                if (this.I) {
                    commentsContainer.c();
                }
                i24.a aVar = this.f162084x;
                if (aVar != null) {
                    aVar.dismiss();
                }
            } else if (i16 == 3) {
                this.C = this.f162077q;
                this.D = 0;
                view.animate().cancel();
                View view6 = this.f162070g;
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal3 = c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "switchState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "switchState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.animate().alpha(1.0f).start();
                commentsContainer.animate().alpha(0.0f).withEndAction(new e1(this)).start();
                recyclerView.animate().cancel();
                recyclerView.setVisibility(0);
                recyclerView.setAlpha(1.0f);
                qVar.v(this.f162079s.f441061g);
                qVar.notifyDataSetChanged();
                recyclerView.setAdapter(qVar);
                RecyclerView recyclerView2 = this.f162068e;
                int size = this.f162079s.f441061g.size() - 1;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(Integer.valueOf(size));
                Collections.reverse(arrayList6);
                ie0.a.d(recyclerView2, arrayList6.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "switchState", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                recyclerView2.Z0(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(recyclerView2, "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "switchState", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                recyclerView.post(new f1(this));
            } else if (i16 == 5) {
                commentsContainer.a();
                commentsContainer.setVisibility(8);
                recyclerView.animate().alpha(0.0f).withEndAction(new b1(this)).start();
                this.f162086z = true;
                Context context = getContext();
                o.f(context, "getContext(...)");
                i24.a aVar2 = new i24.a(context);
                this.f162084x = aVar2;
                StoryCommentInputView storyCommentInputView11 = aVar2.f266370f;
                if (storyCommentInputView11 != null) {
                    storyCommentInputView11.setHostStory(qVar.f235275e);
                }
                i24.a aVar3 = this.f162084x;
                StoryCommentInputView storyCommentInputView12 = aVar3 != null ? aVar3.f266370f : null;
                if (storyCommentInputView12 != null) {
                    storyCommentInputView12.setCommentInputCallback(pVar2);
                }
                i24.a aVar4 = this.f162084x;
                StoryCommentInputView storyCommentInputView13 = aVar4 != null ? aVar4.f266370f : null;
                if (storyCommentInputView13 != null) {
                    storyCommentInputView13.setCommentReplyCallback(pVar);
                }
                i24.a aVar5 = this.f162084x;
                if (aVar5 != null && (storyCommentInputView10 = aVar5.f266370f) != null) {
                    storyCommentInputView10.c((CharSequence) this.B.get(this.C), this.C, true);
                }
                i24.a aVar6 = this.f162084x;
                if (aVar6 != null && (storyCommentInputView9 = aVar6.f266370f) != null) {
                    storyCommentInputView9.f162054o.setVisibility(0);
                }
                i24.a aVar7 = this.f162084x;
                if (aVar7 != null && (storyCommentInputView8 = aVar7.f266370f) != null) {
                    LinkedList storyComments = this.f162079s.f441061g;
                    o.g(storyComments, "storyComments");
                    storyCommentInputView8.f162055p.v(storyComments);
                }
                i24.a aVar8 = this.f162084x;
                if (aVar8 != null && (storyCommentInputView7 = aVar8.f266370f) != null) {
                    storyCommentInputView7.f162055p.notifyDataSetChanged();
                }
                i24.a aVar9 = this.f162084x;
                if (aVar9 != null && (storyCommentInputView6 = aVar9.f266370f) != null) {
                    int i17 = this.E;
                    ArrayList arrayList7 = new ArrayList();
                    ThreadLocal threadLocal4 = c.f279565a;
                    arrayList7.add(Integer.valueOf(i17));
                    Collections.reverse(arrayList7);
                    ie0.a.d(storyCommentInputView6, arrayList7.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "switchState", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                    storyCommentInputView6.f162054o.post(new h0(storyCommentInputView6, ((Integer) arrayList7.get(0)).intValue()));
                    ie0.a.f(storyCommentInputView6, "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "switchState", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                }
                i24.a aVar10 = this.f162084x;
                if (aVar10 != null) {
                    aVar10.show();
                }
                this.f162085y = false;
                i24.a aVar11 = this.f162084x;
                if (aVar11 != null) {
                    aVar11.setOnDismissListener(new c1(this));
                }
            }
        } else {
            this.C = this.f162077q;
            this.D = 0;
            commentsContainer.a();
            recyclerView.setVisibility(8);
            commentsContainer.setVisibility(8);
            this.f162086z = false;
            Context context2 = getContext();
            o.f(context2, "getContext(...)");
            i24.a aVar12 = new i24.a(context2);
            this.f162084x = aVar12;
            StoryCommentInputView storyCommentInputView14 = aVar12.f266370f;
            if (storyCommentInputView14 != null) {
                storyCommentInputView14.setHostStory(qVar.f235275e);
            }
            i24.a aVar13 = this.f162084x;
            StoryCommentInputView storyCommentInputView15 = aVar13 != null ? aVar13.f266370f : null;
            if (storyCommentInputView15 != null) {
                storyCommentInputView15.setCommentInputCallback(pVar2);
            }
            i24.a aVar14 = this.f162084x;
            StoryCommentInputView storyCommentInputView16 = aVar14 != null ? aVar14.f266370f : null;
            if (storyCommentInputView16 != null) {
                storyCommentInputView16.setCommentReplyCallback(pVar);
            }
            i24.a aVar15 = this.f162084x;
            if (aVar15 != null && (storyCommentInputView5 = aVar15.f266370f) != null) {
                storyCommentInputView5.c(this.A, "", false);
            }
            i24.a aVar16 = this.f162084x;
            if (aVar16 != null && (storyCommentInputView4 = aVar16.f266370f) != null) {
                storyCommentInputView4.f162054o.setVisibility(0);
            }
            i24.a aVar17 = this.f162084x;
            if (aVar17 != null && (storyCommentInputView3 = aVar17.f266370f) != null) {
                LinkedList storyComments2 = this.f162079s.f441061g;
                o.g(storyComments2, "storyComments");
                storyCommentInputView3.f162055p.v(storyComments2);
            }
            i24.a aVar18 = this.f162084x;
            if (aVar18 != null && (storyCommentInputView2 = aVar18.f266370f) != null) {
                storyCommentInputView2.f162055p.notifyDataSetChanged();
            }
            i24.a aVar19 = this.f162084x;
            if (aVar19 != null && (storyCommentInputView = aVar19.f266370f) != null) {
                int size2 = this.f162079s.f441061g.size() - 1;
                ArrayList arrayList8 = new ArrayList();
                ThreadLocal threadLocal5 = c.f279565a;
                arrayList8.add(Integer.valueOf(size2));
                Collections.reverse(arrayList8);
                ie0.a.d(storyCommentInputView, arrayList8.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "switchState", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                storyCommentInputView.f162054o.post(new h0(storyCommentInputView, ((Integer) arrayList8.get(0)).intValue()));
                ie0.a.f(storyCommentInputView, "com/tencent/mm/plugin/story/ui/view/StoryCommentView", "switchState", "(I)V", "Undefined", "scrollToPosition", "(I)V");
            }
            i24.a aVar20 = this.f162084x;
            if (aVar20 != null) {
                aVar20.show();
            }
            this.f162085y = false;
            i24.a aVar21 = this.f162084x;
            if (aVar21 != null) {
                aVar21.setOnDismissListener(new a1(this));
            }
        }
        l lVar = this.stateChangeCallback;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(this.f162081u));
        }
    }

    public final a getOutsideClickListener() {
        return this.outsideClickListener;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final l getStateChangeCallback() {
        return this.stateChangeCallback;
    }

    public final void setOutsideClickListener(a aVar) {
        this.outsideClickListener = aVar;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public final void setStateChangeCallback(l lVar) {
        this.stateChangeCallback = lVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoryCommentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
