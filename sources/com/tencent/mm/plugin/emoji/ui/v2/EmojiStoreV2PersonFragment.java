package com.tencent.mm.plugin.emoji.ui.v2;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonStoreActionStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.gg0;

/* loaded from: classes10.dex */
public class EmojiStoreV2PersonFragment extends EmojiStoreV2BaseFragment {
    public boolean Q = false;
    public ot1.s R;

    @Override // com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment
    public void P(int i16, int i17, n1 n1Var) {
        super.P(i16, i17, n1Var);
        EmojiStoreV2HotBarView emojiStoreV2HotBarView = this.f92729o;
        if (emojiStoreV2HotBarView != null) {
            if (com.tencent.mm.plugin.emoji.model.o.a().f92195c) {
                emojiStoreV2HotBarView.f92743e.setText(R.string.bwh);
            } else {
                emojiStoreV2HotBarView.f92743e.setText(R.string.bwg);
            }
        }
    }

    @Override // com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment
    public int S() {
        return 9;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment
    public boolean V() {
        return false;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment
    public pt1.b W() {
        ot1.s sVar = new ot1.s(getContext(), false);
        this.R = sVar;
        return sVar;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment
    public void Y() {
        gg0 gg0Var;
        EmoticonStoreActionStruct emoticonStoreActionStruct = this.G;
        try {
            int firstVisiblePosition = this.f92731q.getFirstVisiblePosition();
            if (firstVisiblePosition < 1) {
                firstVisiblePosition = 1;
            }
            int lastVisiblePosition = this.f92731q.getLastVisiblePosition();
            if (lastVisiblePosition - firstVisiblePosition <= 0) {
                return;
            }
            LinkedList linkedList = new LinkedList();
            for (int i16 = firstVisiblePosition - 1; i16 < lastVisiblePosition - 1; i16++) {
                for (int i17 = 0; i17 < 3; i17++) {
                    ot1.s sVar = this.R;
                    boolean z16 = sVar.f322297q;
                    int i18 = sVar.f322293m;
                    pt1.i item = sVar.getItem((z16 ? i18 * i16 : (i18 * i16) + sVar.f322294n) + i17);
                    if (item != null && (gg0Var = item.f330603b) != null) {
                        linkedList.add(new nu1.j(i16 + 1, gg0Var.f399873f, gg0Var, item.f330612k));
                    }
                }
            }
            emoticonStoreActionStruct.f53306f = 1;
            nu1.j.f314734e.a(emoticonStoreActionStruct, linkedList);
            emoticonStoreActionStruct.k();
        } catch (Exception e16) {
            m2.n("MicroMsg.emoji.EmojiStoreV2PersonFragment", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.ui.MMFragment
    public int getLayoutId() {
        return R.layout.a7w;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment, com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.G.f53305e = 2;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment, com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment, com.tencent.mm.ui.MMFragment, com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment, com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        EmojiStoreV2HotBarView emojiStoreV2HotBarView = this.f92729o;
        if (emojiStoreV2HotBarView != null) {
            emojiStoreV2HotBarView.b();
        }
    }

    @Override // com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment, com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment, com.tencent.mm.ui.MMFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2BaseFragment, com.tencent.mm.ui.MMFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z16) {
        super.setUserVisibleHint(z16);
        if (this.Q || !z16) {
            return;
        }
        this.Q = true;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12740, 4, "", "", "", 2, 2);
    }
}
