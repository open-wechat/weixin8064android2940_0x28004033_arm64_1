package com.tencent.mm.plugin.game.luggage.ui.circle;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.c2;
import bq.c0;
import bv4.n0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.a6;
import com.tencent.mm.feature.emoji.u0;
import com.tencent.mm.game.report.l;
import com.tencent.mm.pluginsdk.ui.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import do2.a;
import dq.a1;
import dq.x0;
import gq.l0;
import gq.p;
import gq.y;
import gq.z0;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lf0.e;
import lf0.g;
import org.json.JSONException;
import ov2.r;
import rg0.j1;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010$\u001a\u00020#\u0012\b\u0010&\u001a\u0004\u0018\u00010%\u00a2\u0006\u0004\b'\u0010(B#\b\u0016\u0012\u0006\u0010$\u001a\u00020#\u0012\b\u0010&\u001a\u0004\u0018\u00010%\u0012\u0006\u0010)\u001a\u00020\t\u00a2\u0006\u0004\b'\u0010*J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016J\u0006\u0010\f\u001a\u00020\u0002R\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!\u00a8\u0006+"}, d2 = {"Lcom/tencent/mm/plugin/game/luggage/ui/circle/GameEmojiPickView;", "Landroid/widget/FrameLayout;", "", "emojiStr", "Loh5/f0;", "setEmojiStr", "Lcom/tencent/mm/pluginsdk/ui/k0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnTextOperationListener", "", "visibility", "setVisibility", "getImeEmojiConfig", "", "m", "Z", "getCanShowEmoji", "()Z", "setCanShowEmoji", "(Z)V", "canShowEmoji", "n", "Ljava/lang/String;", "getPickEmojiStr", "()Ljava/lang/String;", "setPickEmojiStr", "(Ljava/lang/String;)V", "pickEmojiStr", "o", "I", "getMsourceScene", "()I", "setMsourceScene", "(I)V", "msourceScene", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "luggage-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class GameEmojiPickView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public k0 f131573d;

    /* renamed from: e, reason: collision with root package name */
    public final l0 f131574e;

    /* renamed from: f, reason: collision with root package name */
    public final x0 f131575f;

    /* renamed from: g, reason: collision with root package name */
    public final gq.k0 f131576g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f131577h;

    /* renamed from: i, reason: collision with root package name */
    public String f131578i;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public boolean canShowEmoji;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public String pickEmojiStr;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public int msourceScene;

    /* renamed from: p, reason: collision with root package name */
    public e f131582p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameEmojiPickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        ((u0) ((a6) n0.c(a6.class))).getClass();
        a aVar = new a();
        this.f131574e = aVar;
        z0 z0Var = new z0();
        x0 x0Var = new x0();
        this.f131575f = x0Var;
        ((u0) ((a6) n0.c(a6.class))).getClass();
        p pVar = new p(0, null, null, 6, null);
        this.f131576g = pVar;
        this.f131577h = new LinkedList();
        this.f131578i = "";
        this.pickEmojiStr = "";
        ad.b(getContext()).inflate(R.layout.bfq, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.lq9);
        o.f(viewFindViewById, "findViewById(...)");
        GameEmojiPanelRecyclerView gameEmojiPanelRecyclerView = (GameEmojiPanelRecyclerView) viewFindViewById;
        GameEmojiLayoutManager gameEmojiLayoutManager = new GameEmojiLayoutManager(getContext(), z0Var.f255235b);
        gameEmojiPanelRecyclerView.setHasFixedSize(true);
        gameEmojiPanelRecyclerView.setAdapter(aVar);
        gameEmojiPanelRecyclerView.setSizeResolver(z0Var);
        gameEmojiPanelRecyclerView.setPanelLifeCycle(x0Var);
        gameEmojiPanelRecyclerView.setLayoutManager(gameEmojiLayoutManager);
        gameEmojiPanelRecyclerView.setFocusable(false);
        gameEmojiPanelRecyclerView.setItemAnimator(null);
        aVar.f255293f = pVar;
        this.f131578i = getImeEmojiConfig();
        a();
    }

    public final void a() {
        setVisibility(8);
        if (this.f131578i.length() == 0) {
            return;
        }
        try {
            e jSONArray = new g(this.f131578i).getJSONArray("default");
            this.f131582p = jSONArray;
            LinkedList linkedList = this.f131577h;
            if (jSONArray != null) {
                int length = jSONArray.length();
                int i16 = 0;
                while (i16 < length) {
                    c0 c0Var = new c0(jSONArray.getString(i16));
                    i16++;
                    linkedList.add(new a1(c0Var, false, i16));
                }
            }
            if (!linkedList.isEmpty()) {
                this.canShowEmoji = true;
            }
        } catch (Exception e16) {
            m2.e("GameEmojiPickView", "parse data error, exception : %s", e16);
        }
    }

    public final boolean getCanShowEmoji() {
        return this.canShowEmoji;
    }

    public final String getImeEmojiConfig() {
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("IMEmoji");
        return strD == null ? "" : strD;
    }

    public final int getMsourceScene() {
        return this.msourceScene;
    }

    public final String getPickEmojiStr() {
        return this.pickEmojiStr;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f131575f.a();
    }

    public final void setCanShowEmoji(boolean z16) {
        this.canShowEmoji = z16;
    }

    public final void setEmojiStr(String emojiStr) {
        o.g(emojiStr, "emojiStr");
        this.f131578i = "{\"default\":" + emojiStr + '}';
        LinkedList linkedList = this.f131577h;
        linkedList.clear();
        a();
        Object obj = this.f131574e;
        ((y) obj).A(linkedList);
        ((c2) obj).notifyDataSetChanged();
    }

    public final void setMsourceScene(int i16) {
        this.msourceScene = i16;
    }

    public final void setOnTextOperationListener(k0 listener) {
        o.g(listener, "listener");
        this.f131573d = listener;
        ((p) this.f131576g).f255248e = new r(this);
    }

    public final void setPickEmojiStr(String str) {
        o.g(str, "<set-?>");
        this.pickEmojiStr = str;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        if (i16 != 0 || !this.canShowEmoji) {
            super.setVisibility(8);
            return;
        }
        super.setVisibility(i16);
        if (this.f131582p != null) {
            g gVar = new g();
            try {
                gVar.h("emoticonIDArray", String.valueOf(this.f131582p));
            } catch (JSONException unused) {
            }
            l.c(getContext(), 90, 9001, 0, 1, this.msourceScene, gVar.toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameEmojiPickView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        ((u0) ((a6) n0.c(a6.class))).getClass();
        a aVar = new a();
        this.f131574e = aVar;
        z0 z0Var = new z0();
        x0 x0Var = new x0();
        this.f131575f = x0Var;
        ((u0) ((a6) n0.c(a6.class))).getClass();
        p pVar = new p(0, null, null, 6, null);
        this.f131576g = pVar;
        this.f131577h = new LinkedList();
        this.f131578i = "";
        this.pickEmojiStr = "";
        ad.b(getContext()).inflate(R.layout.bfq, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.lq9);
        o.f(viewFindViewById, "findViewById(...)");
        GameEmojiPanelRecyclerView gameEmojiPanelRecyclerView = (GameEmojiPanelRecyclerView) viewFindViewById;
        GameEmojiLayoutManager gameEmojiLayoutManager = new GameEmojiLayoutManager(getContext(), z0Var.f255235b);
        gameEmojiPanelRecyclerView.setHasFixedSize(true);
        gameEmojiPanelRecyclerView.setAdapter(aVar);
        gameEmojiPanelRecyclerView.setSizeResolver(z0Var);
        gameEmojiPanelRecyclerView.setPanelLifeCycle(x0Var);
        gameEmojiPanelRecyclerView.setLayoutManager(gameEmojiLayoutManager);
        gameEmojiPanelRecyclerView.setFocusable(false);
        gameEmojiPanelRecyclerView.setItemAnimator(null);
        aVar.f255293f = pVar;
        this.f131578i = getImeEmojiConfig();
        a();
    }
}
