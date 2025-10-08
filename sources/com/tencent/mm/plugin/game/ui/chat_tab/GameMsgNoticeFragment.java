package com.tencent.mm.plugin.game.ui.chat_tab;

import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.ui.message.InteractiveMsgMRecycleView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/game/ui/chat_tab/GameMsgNoticeFragment;", "Lcom/tencent/mm/plugin/game/ui/chat_tab/AbsGameRoomFragment;", "<init>", "()V", "plugin-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GameMsgNoticeFragment extends AbsGameRoomFragment {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f132691s = 0;

    /* renamed from: e, reason: collision with root package name */
    public xu2.a f132693e;

    /* renamed from: g, reason: collision with root package name */
    public WxRefreshLayout f132695g;

    /* renamed from: h, reason: collision with root package name */
    public InteractiveMsgMRecycleView f132696h;

    /* renamed from: i, reason: collision with root package name */
    public pw2.b f132697i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.plugin.game.model.e1 f132698m;

    /* renamed from: n, reason: collision with root package name */
    public int f132699n;

    /* renamed from: o, reason: collision with root package name */
    public int f132700o;

    /* renamed from: d, reason: collision with root package name */
    public final String f132692d = "InteractiveMsg";

    /* renamed from: f, reason: collision with root package name */
    public boolean f132694f = true;

    /* renamed from: p, reason: collision with root package name */
    public int f132701p = 15;

    /* renamed from: q, reason: collision with root package name */
    public final int f132702q = 15;

    /* renamed from: r, reason: collision with root package name */
    public String f132703r = "";

    public final String N(Integer num) throws JSONException {
        int iIntValue = num != null ? num.intValue() : 0;
        HashMap map = new HashMap();
        if (iIntValue > 0) {
            map.put("RedDot", "1");
        } else {
            map.put("RedDot", "2");
        }
        map.put("TotalNum", String.valueOf(iIntValue));
        String strB = com.tencent.mm.game.report.l.b(map);
        kotlin.jvm.internal.o.f(strB, "genExtInfo(...)");
        return strB;
    }

    public final void O(pw2.b holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        q5.a aVar = holder.f20433g;
        kotlin.jvm.internal.o.e(aVar, "null cannot be cast to non-null type com.tencent.mm.plugin.gamelife.databinding.GamelifeConversationNormalItemBinding");
        jw2.b bVar = (jw2.b) aVar;
        View view = holder.itemView;
        view.setOnClickListener(new c0(view, this));
        bVar.f284433b.setImageResource(R.raw.game_notify_bell);
        itemView.setBackgroundResource(R.drawable.f38111q2);
        bVar.f284434c.setText(R.string.fny);
        TextView textView = bVar.f284435d;
        textView.setVisibility(0);
        bVar.f284439h.setVisibility(8);
        bVar.f284438g.setVisibility(0);
        View view2 = bVar.f284436e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/chat_tab/GameMsgNoticeFragment", "onBindHeaderViewHolder", "(Lcom/tencent/mm/plugin/gamelife/ui/GameLifeConversationAdapter$ConversationViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/game/ui/chat_tab/GameMsgNoticeFragment", "onBindHeaderViewHolder", "(Lcom/tencent/mm/plugin/gamelife/ui/GameLifeConversationAdapter$ConversationViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = bVar.f284437f;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/chat_tab/GameMsgNoticeFragment", "onBindHeaderViewHolder", "(Lcom/tencent/mm/plugin/gamelife/ui/GameLifeConversationAdapter$ConversationViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/game/ui/chat_tab/GameMsgNoticeFragment", "onBindHeaderViewHolder", "(Lcom/tencent/mm/plugin/gamelife/ui/GameLifeConversationAdapter$ConversationViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iFa = ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).fa(2);
        holder.itemView.setTag(Integer.valueOf(iFa));
        ImageView imageView = bVar.f284442k;
        if (iFa > 0) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        com.tencent.mm.plugin.game.model.e1 e1Var = this.f132698m;
        com.tencent.mm.plugin.game.model.e1 e1Var2 = null;
        if (e1Var == null || e1Var.field_showType != 2) {
            ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).getClass();
            String string = a3.f181960a.getString(R.string.foq);
            Cursor cursorV1 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().v1(2);
            if (cursorV1 != null) {
                if (cursorV1.moveToFirst()) {
                    e1Var2 = new com.tencent.mm.plugin.game.model.e1();
                    e1Var2.convertFrom(cursorV1);
                }
                cursorV1.close();
            }
            if (e1Var2 != null) {
                e1Var2.y0();
                string = e1Var2.W1.f131977c;
                if (x8.K0(string)) {
                    string = e1Var2.Y1.f131967b;
                }
                if (x8.K0(string)) {
                    string = a3.f181960a.getString(R.string.flm);
                }
                int iX1 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().X1(2);
                if (iX1 > 1) {
                    string = a3.f181960a.getString(R.string.fnz, Integer.valueOf(iX1), string);
                }
            }
            textView.setText(string);
        } else {
            e1Var.y0();
            com.tencent.mm.plugin.game.model.e1 e1Var3 = this.f132698m;
            if (e1Var3 == null) {
                kotlin.jvm.internal.o.o("messageByGameMsgId");
                throw null;
            }
            String mDesc = e1Var3.W1.f131977c;
            kotlin.jvm.internal.o.f(mDesc, "mText");
            if (x8.K0(mDesc)) {
                com.tencent.mm.plugin.game.model.e1 e1Var4 = this.f132698m;
                if (e1Var4 == null) {
                    kotlin.jvm.internal.o.o("messageByGameMsgId");
                    throw null;
                }
                mDesc = e1Var4.Y1.f131967b;
                kotlin.jvm.internal.o.f(mDesc, "mDesc");
            }
            if (x8.K0(mDesc)) {
                mDesc = a3.f181960a.getString(R.string.flm);
                kotlin.jvm.internal.o.f(mDesc, "getString(...)");
            }
            textView.setText(mDesc);
        }
        if (this.f132694f) {
            this.f132694f = false;
            com.tencent.mm.game.report.l.c(a3.f181960a, 21, 2101, 2, 1, (int) nw2.a.f314870a, N(Integer.valueOf(iFa)));
        }
    }

    public final void P() {
        pw2.b bVar = this.f132697i;
        if (bVar == null) {
            return;
        }
        if (bVar == null) {
            kotlin.jvm.internal.o.o("headerHolder");
            throw null;
        }
        q5.a aVar = bVar.f20433g;
        kotlin.jvm.internal.o.e(aVar, "null cannot be cast to non-null type com.tencent.mm.plugin.gamelife.databinding.GamelifeConversationNormalItemBinding");
        ((jw2.b) aVar).f284442k.setVisibility(0);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f132700o = bundle.getInt("fromScene", 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.o.g(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.bbl, viewGroup, false);
        int i16 = R.id.dfk;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewInflate, R.id.dfk);
        if (linearLayout != null) {
            i16 = R.id.gm_;
            FrameLayout frameLayout = (FrameLayout) q5.b.a(viewInflate, R.id.gm_);
            if (frameLayout != null) {
                i16 = R.id.gma;
                InteractiveMsgMRecycleView interactiveMsgMRecycleView = (InteractiveMsgMRecycleView) q5.b.a(viewInflate, R.id.gma);
                if (interactiveMsgMRecycleView != null) {
                    LinearLayout linearLayout2 = (LinearLayout) viewInflate;
                    ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.h8d);
                    if (imageView != null) {
                        WxRefreshLayout wxRefreshLayout = (WxRefreshLayout) q5.b.a(viewInflate, R.id.ilk);
                        if (wxRefreshLayout != null) {
                            TextView textView = (TextView) q5.b.a(viewInflate, R.id.ilo);
                            if (textView != null) {
                                this.f132693e = new xu2.a(linearLayout2, linearLayout, frameLayout, interactiveMsgMRecycleView, linearLayout2, imageView, wxRefreshLayout, textView);
                                jw2.b bVarA = jw2.b.a(inflater, viewGroup, false);
                                LinearLayout linearLayout3 = bVarA.f284432a;
                                kotlin.jvm.internal.o.f(linearLayout3, "getRoot(...)");
                                pw2.b bVar = new pw2.b(linearLayout3, bVarA);
                                this.f132697i = bVar;
                                View itemView = bVar.itemView;
                                kotlin.jvm.internal.o.f(itemView, "itemView");
                                this.f132699n = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().X1(1);
                                pw2.b bVar2 = this.f132697i;
                                if (bVar2 == null) {
                                    kotlin.jvm.internal.o.o("headerHolder");
                                    throw null;
                                }
                                O(bVar2);
                                xu2.a aVar = this.f132693e;
                                kotlin.jvm.internal.o.d(aVar);
                                View viewFindViewById = aVar.f427672a.findViewById(R.id.gma);
                                kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                                InteractiveMsgMRecycleView interactiveMsgMRecycleView2 = (InteractiveMsgMRecycleView) viewFindViewById;
                                this.f132696h = interactiveMsgMRecycleView2;
                                interactiveMsgMRecycleView2.addHeaderView(itemView);
                                InteractiveMsgMRecycleView interactiveMsgMRecycleView3 = this.f132696h;
                                if (interactiveMsgMRecycleView3 == null) {
                                    kotlin.jvm.internal.o.o("gameInteractiveMsgView");
                                    throw null;
                                }
                                interactiveMsgMRecycleView3.setmContext(getContext());
                                InteractiveMsgMRecycleView interactiveMsgMRecycleView4 = this.f132696h;
                                if (interactiveMsgMRecycleView4 == null) {
                                    kotlin.jvm.internal.o.o("gameInteractiveMsgView");
                                    throw null;
                                }
                                interactiveMsgMRecycleView4.setmFromScene(this.f132700o);
                                InteractiveMsgMRecycleView interactiveMsgMRecycleView5 = this.f132696h;
                                if (interactiveMsgMRecycleView5 == null) {
                                    kotlin.jvm.internal.o.o("gameInteractiveMsgView");
                                    throw null;
                                }
                                interactiveMsgMRecycleView5.setFromMsgId(this.f132703r);
                                InteractiveMsgMRecycleView interactiveMsgMRecycleView6 = this.f132696h;
                                if (interactiveMsgMRecycleView6 == null) {
                                    kotlin.jvm.internal.o.o("gameInteractiveMsgView");
                                    throw null;
                                }
                                c2 adapter = interactiveMsgMRecycleView6.getAdapter();
                                kotlin.jvm.internal.o.d(adapter);
                                if (adapter.getItemCount() <= 1) {
                                    xu2.a aVar2 = this.f132693e;
                                    kotlin.jvm.internal.o.d(aVar2);
                                    aVar2.f427673b.setVisibility(0);
                                }
                                InteractiveMsgMRecycleView interactiveMsgMRecycleView7 = this.f132696h;
                                if (interactiveMsgMRecycleView7 == null) {
                                    kotlin.jvm.internal.o.o("gameInteractiveMsgView");
                                    throw null;
                                }
                                c2 adapter2 = interactiveMsgMRecycleView7.getAdapter();
                                kotlin.jvm.internal.o.d(adapter2);
                                adapter2.registerAdapterDataObserver(new d0(this));
                                if (oj.C()) {
                                    xu2.a aVar3 = this.f132693e;
                                    kotlin.jvm.internal.o.d(aVar3);
                                    ((ImageView) aVar3.f427673b.findViewById(R.id.h8d)).setImageResource(R.drawable.c6g);
                                } else {
                                    xu2.a aVar4 = this.f132693e;
                                    kotlin.jvm.internal.o.d(aVar4);
                                    ((ImageView) aVar4.f427673b.findViewById(R.id.h8d)).setImageResource(R.raw.game_interactive_empty);
                                }
                                xu2.a aVar5 = this.f132693e;
                                kotlin.jvm.internal.o.d(aVar5);
                                View viewFindViewById2 = aVar5.f427672a.findViewById(R.id.ilk);
                                kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                                WxRefreshLayout wxRefreshLayout2 = (WxRefreshLayout) viewFindViewById2;
                                this.f132695g = wxRefreshLayout2;
                                g75.a aVar6 = new g75.a();
                                aVar6.f236599a = 0.5f;
                                aVar6.f236600b = 300;
                                aVar6.f236601c = true;
                                aVar6.f236603e = true;
                                aVar6.f236604f = true;
                                aVar6.f236605g = true;
                                aVar6.f236606h = false;
                                aVar6.f236607i = false;
                                aVar6.f236608j = true;
                                aVar6.f236609k = true;
                                aVar6.f236610l = true;
                                aVar6.f236611m = false;
                                aVar6.f236612n = false;
                                aVar6.f236613o = true;
                                aVar6.f236614p = false;
                                aVar6.f236615q = false;
                                wxRefreshLayout2.setCommonConfig(aVar6);
                                WxRefreshLayout wxRefreshLayout3 = this.f132695g;
                                if (wxRefreshLayout3 == null) {
                                    kotlin.jvm.internal.o.o("refreshLayout");
                                    throw null;
                                }
                                wxRefreshLayout3.setOnSimpleAction(new b0(this));
                                xu2.a aVar7 = this.f132693e;
                                kotlin.jvm.internal.o.d(aVar7);
                                LinearLayout linearLayout4 = aVar7.f427672a;
                                kotlin.jvm.internal.o.f(linearLayout4, "getRoot(...)");
                                return linearLayout4;
                            }
                            i16 = R.id.ilo;
                        } else {
                            i16 = R.id.ilk;
                        }
                    } else {
                        i16 = R.id.h8d;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        if (this.f132697i != null) {
            InteractiveMsgMRecycleView interactiveMsgMRecycleView = this.f132696h;
            if (interactiveMsgMRecycleView == null) {
                kotlin.jvm.internal.o.o("gameInteractiveMsgView");
                throw null;
            }
            Handler handler = interactiveMsgMRecycleView.f133060h2;
            if (handler != null) {
                Runnable runnable = interactiveMsgMRecycleView.f133058f2;
                if (runnable != null) {
                    handler.removeCallbacks(runnable);
                }
                interactiveMsgMRecycleView.f133060h2 = null;
            }
        }
        super.onDestroyView();
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        HashMap map = new HashMap();
        map.put("tab", "1");
        map.put("newmsg", String.valueOf(this.f132699n));
        com.tencent.mm.game.report.l.c(getContext(), 13, 1300, 0, 1, this.f132700o, com.tencent.mm.game.report.l.b(map));
        this.f132699n = 0;
        pw2.b bVar = this.f132697i;
        if (bVar == null) {
            kotlin.jvm.internal.o.o("headerHolder");
            throw null;
        }
        O(bVar);
        InteractiveMsgMRecycleView interactiveMsgMRecycleView = this.f132696h;
        if (interactiveMsgMRecycleView == null) {
            kotlin.jvm.internal.o.o("gameInteractiveMsgView");
            throw null;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new com.tencent.mm.plugin.game.ui.message.v(interactiveMsgMRecycleView));
    }
}
