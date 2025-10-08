package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.ui.FinderEmojiSelectUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class gb extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiListUIC f126446d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(FinderEmojiListUIC finderEmojiListUIC) {
        super(1);
        this.f126446d = finderEmojiListUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        bq.a0 a0Var = (bq.a0) obj;
        kotlin.jvm.internal.o.d(a0Var);
        FinderEmojiListUIC finderEmojiListUIC = this.f126446d;
        finderEmojiListUIC.getClass();
        if (finderEmojiListUIC.getActivity() instanceof FinderProfileUI) {
            String ProductID = ((sf2.n) a0Var).f355479d.f239852d;
            kotlin.jvm.internal.o.f(ProductID, "ProductID");
            vj.c0 c0Var = new vj.c0(ProductID);
            c0Var.f383223f = 106;
            c0Var.f383170a = 57;
            com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
            if (p6Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderEmojiListUIC", "emoticon liteapp service not found", null);
            } else {
                ((com.tencent.mm.feature.emoji.t3) p6Var).aa(finderEmojiListUIC.getContext(), c0Var);
            }
        } else if (finderEmojiListUIC.getActivity() instanceof FinderEmojiSelectUI) {
            FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
            finderJumpInfo.setJumpinfo_type(3);
            finderJumpInfo.setBusiness_type(6);
            gf5.f7 f7Var = ((sf2.n) a0Var).f355479d;
            finderJumpInfo.setWording(f7Var.f239854f);
            finderJumpInfo.setRecommend_reason("\u8868\u60c5\u4e13\u8f91");
            finderJumpInfo.setSource(1);
            NativeInfo nativeInfo = new NativeInfo();
            nativeInfo.setNative_type(6);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("productId", f7Var.f239852d);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, f7Var.f239854f);
            nativeInfo.setNecessary_params(jSONObject.toString());
            finderJumpInfo.setNative_info(nativeInfo);
            Intent intent = new Intent();
            intent.putExtra("JUMP_INFO", finderJumpInfo.toByteArray());
            finderEmojiListUIC.getActivity().setResult(-1, intent);
            finderEmojiListUIC.getActivity().finish();
        }
        return oh5.f0.f319900a;
    }
}
