package com.tencent.mm.plugin.game.ui.chat_tab;

import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GamePBCacheEvent;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomRecInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.Color;
import com.tencent.mm.plugin.game.autogen.chatroom.ContentBlock;
import com.tencent.mm.plugin.game.autogen.chatroom.GetCanJoinChatroomRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.GetCanJoinChatroomResponse;
import com.tencent.mm.plugin.game.autogen.chatroom.Lbs;
import com.tencent.mm.plugin.game.autogen.chatroom.MyChatroomNotice;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMNeat7extView;
import dl.ve;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/game/ui/chat_tab/GameRoomStaggeredListFragment;", "Lcom/tencent/mm/plugin/game/ui/chat_tab/AbsGameRoomFragment;", "Lcom/tencent/mm/modelbase/u0;", "plugin-game_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GameRoomStaggeredListFragment extends AbsGameRoomFragment implements com.tencent.mm.modelbase.u0 {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f132708f = 0;

    /* renamed from: d, reason: collision with root package name */
    public xu2.d f132709d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f132710e;

    public final void N(GetCanJoinChatroomResponse getCanJoinChatroomResponse, Lbs lbs) throws Exception {
        GradientDrawable gradientDrawable;
        if (getCanJoinChatroomResponse == null) {
            return;
        }
        m2.j("StaggeredChatroom", "onSceneEnd rec Chatroom size  " + getCanJoinChatroomResponse.chatroom_info_list.size(), null);
        LinkedList<ChatroomRecInfo> linkedList = getCanJoinChatroomResponse.chatroom_info_list;
        int length = 0;
        if (linkedList == null || linkedList.isEmpty()) {
            throw null;
        }
        if (this.f132710e) {
            throw null;
        }
        View viewInflate = LayoutInflater.from(requireContext()).inflate(R.layout.f44491rz, (ViewGroup) null, false);
        MyChatroomNotice myChatroomNotice = mu2.b.f307123i;
        if (myChatroomNotice != null) {
            kotlin.jvm.internal.o.d(viewInflate);
            if (!x8.L0(myChatroomNotice.content_list) && myChatroomNotice.bg_color != null) {
                View viewFindViewById = viewInflate.findViewById(R.id.kth);
                MMNeat7extView mMNeat7extView = (MMNeat7extView) viewInflate.findViewById(R.id.ktq);
                mMNeat7extView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w(mMNeat7extView, new com.tencent.mm.pluginsdk.ui.span.w0(mMNeat7extView.getContext())));
                View viewFindViewById2 = viewInflate.findViewById(R.id.ktb);
                float fQ = is4.a.q(requireContext());
                viewFindViewById2.getLayoutParams().height = (int) (viewFindViewById2.getLayoutParams().height * fQ);
                viewFindViewById2.getLayoutParams().width = (int) (viewFindViewById2.getLayoutParams().width * fQ);
                viewFindViewById2.requestLayout();
                viewFindViewById2.setOnClickListener(new g0(viewFindViewById));
                Integer numL = bu2.y.l(oj.C() ? myChatroomNotice.bg_color.dark_color : myChatroomNotice.bg_color.light_color);
                if (numL != null && (gradientDrawable = (GradientDrawable) viewFindViewById.getBackground()) != null) {
                    gradientDrawable.setColor(numL.intValue());
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/chat_tab/GameRoomStaggeredListFragment", "handleGamePermission", "(Lcom/tencent/mm/plugin/game/autogen/chatroom/MyChatroomNotice;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/game/ui/chat_tab/GameRoomStaggeredListFragment", "handleGamePermission", "(Lcom/tencent/mm/plugin/game/autogen/chatroom/MyChatroomNotice;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    Iterator<ContentBlock> it = myChatroomNotice.content_list.iterator();
                    while (it.hasNext()) {
                        ContentBlock next = it.next();
                        if (!x8.K0(next.content)) {
                            Color color = next.color;
                            String str = color == null ? null : oj.C() ? color.dark_color : color.light_color;
                            if (str == null) {
                                str = "";
                            }
                            Integer numL2 = bu2.y.l(str);
                            if (numL2 != null) {
                                spannableStringBuilder.append((CharSequence) next.content);
                                if (next.jump_info == null) {
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(numL2.intValue()), length, next.content.length() + length, 33);
                                } else {
                                    spannableStringBuilder.setSpan(new h0(this, next, viewFindViewById), length, next.content.length() + length, 33);
                                }
                                length = spannableStringBuilder.length();
                            }
                        }
                    }
                    mMNeat7extView.b(spannableStringBuilder);
                }
            }
        }
        ((TextView) viewInflate.findViewById(R.id.m6w)).setText(getString(R.string.fox));
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.hyk);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.bottomMargin = is4.a.b(requireContext(), 8);
            layoutParams2.topMargin = is4.a.b(requireContext(), 10);
            linearLayout.setLayoutParams(layoutParams);
        }
        xu2.d dVar = this.f132709d;
        kotlin.jvm.internal.o.d(dVar);
        dVar.f427685b.addHeaderView(viewInflate);
        this.f132710e = true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.o.g(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.bhj, viewGroup, false);
        int i16 = R.id.hkx;
        ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.hkx);
        if (imageView != null) {
            i16 = R.id.f41917hw2;
            LinearLayout linearLayout = (LinearLayout) q5.b.a(viewInflate, R.id.f41917hw2);
            if (linearLayout != null) {
                FrameLayout frameLayout = (FrameLayout) viewInflate;
                MRecyclerView mRecyclerView = (MRecyclerView) q5.b.a(viewInflate, R.id.m8x);
                if (mRecyclerView != null) {
                    this.f132709d = new xu2.d(frameLayout, imageView, linearLayout, frameLayout, mRecyclerView);
                    kotlin.jvm.internal.o.f(frameLayout, "getRoot(...)");
                    return frameLayout;
                }
                i16 = R.id.m8x;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        rg0.j1.d().s(4631, this);
        this.f132709d = null;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        throw null;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Exception {
        if (n1Var != null && n1Var.getType() == 4631 && i16 == 0 && i17 == 0) {
            com.tencent.mm.modelbase.o oVar = ((eu2.i) n1Var).f224014e;
            GetCanJoinChatroomResponse getCanJoinChatroomResponse = (GetCanJoinChatroomResponse) oVar.f66621b.f66604a;
            N(getCanJoinChatroomResponse, ((GetCanJoinChatroomRequest) oVar.f66620a.f66594a).lbs_info);
            if (getCanJoinChatroomResponse != null) {
                GamePBCacheEvent gamePBCacheEvent = new GamePBCacheEvent();
                ve veVar = gamePBCacheEvent.f51714g;
                veVar.f214351a = 2;
                veVar.f214352b = "cache_chatroom_recommend";
                try {
                    veVar.f214353c = getCanJoinChatroomResponse.toByteArray();
                } catch (IOException unused) {
                }
                gamePBCacheEvent.e();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.o.g(view, "view");
        super.onViewCreated(view, bundle);
        rg0.j1.d().a(4631, this);
        xu2.d dVar = this.f132709d;
        kotlin.jvm.internal.o.d(dVar);
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
        MRecyclerView mRecyclerView = dVar.f427685b;
        mRecyclerView.setLayoutManager(staggeredGridLayoutManager);
        mRecyclerView.N(new bw2.f(is4.a.b(requireContext(), 8)));
        throw null;
    }
}
