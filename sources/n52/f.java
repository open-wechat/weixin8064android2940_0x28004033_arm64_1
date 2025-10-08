package n52;

import android.content.Context;
import android.content.Intent;
import bv4.m;
import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.pigeon.live_multiplatform.LiveHybridOpenNativeLiveRoom;
import com.tencent.pigeon.live_multiplatform.LiveHybridOpenNativeParams;
import com.tencent.pigeon.live_multiplatform.LiveHybridOpenNativeProfile;
import com.tencent.pigeon.live_multiplatform.LiveMultiplatformNativeApi;
import di5.l;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import kotlin.Result;
import kotlin.jvm.internal.o;
import ph5.b0;
import pp2.qa;
import qb2.d4;
import v52.f1;
import wq4.jp1;
import wq4.mx3;
import wq4.zg0;
import yc2.h0;
import yc2.m1;
import yc2.t0;
import yc2.u1;
import zb5.e0;

/* loaded from: classes9.dex */
public final class f implements FlutterPlugin, LiveMultiplatformNativeApi {

    /* renamed from: d */
    public final Context f308931d;

    /* renamed from: e */
    public final long f308932e;

    public f(Context context, tb2.e eVar) {
        o.g(context, "context");
        this.f308931d = context;
        this.f308932e = 1L;
    }

    @Override // com.tencent.pigeon.live_multiplatform.LiveMultiplatformNativeApi
    public void getSelfFinderUsername(l callback) {
        o.g(callback, "callback");
        Result.Companion companion = Result.INSTANCE;
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        callback.invoke(Result.m310boximpl(Result.m311constructorimpl(np2.c.e(context))));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        LiveMultiplatformNativeApi.Companion companion = LiveMultiplatformNativeApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        LiveMultiplatformNativeApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        LiveMultiplatformNativeApi.Companion companion = LiveMultiplatformNativeApi.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        LiveMultiplatformNativeApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }

    @Override // com.tencent.pigeon.live_multiplatform.LiveMultiplatformNativeApi
    public void openNativePage(LiveHybridOpenNativeParams params) {
        String username;
        String chnlExtra;
        String chnlExtra2;
        Long itemIndex;
        o.g(params, "params");
        long type = params.getType();
        if (type != 0) {
            if (type == this.f308932e) {
                FinderObject finderObject = new FinderObject();
                LiveHybridOpenNativeProfile openProfile = params.getOpenProfile();
                finderObject.parseFrom(openProfile != null ? openProfile.getFeedPBData() : null);
                FinderContact contact = finderObject.getContact();
                if (contact == null || (username = contact.getUsername()) == null) {
                    return;
                }
                d4.k(d4.f334257a, this.f308931d, new tb2.e(null, 1, null), false, username, null, false, null, 96, null);
                return;
            }
            return;
        }
        FinderObject finderObject2 = new FinderObject();
        LiveHybridOpenNativeLiveRoom openLiveRoom = params.getOpenLiveRoom();
        finderObject2.parseFrom(openLiveRoom != null ? openLiveRoom.getFeedPBData() : null);
        m mVarC = n0.c(qa.class);
        o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        long id6 = finderObject2.getId();
        jp1 liveInfo = finderObject2.getLiveInfo();
        long j16 = liveInfo != null ? liveInfo.getLong(0) : 0L;
        String username2 = finderObject2.getUsername();
        LiveHybridOpenNativeLiveRoom openLiveRoom2 = params.getOpenLiveRoom();
        long jLongValue = (openLiveRoom2 == null || (itemIndex = openLiveRoom2.getItemIndex()) == null) ? 0L : itemIndex.longValue();
        long integer = finderObject2.getLiveInfo() != null ? r9.getInteger(1) : -1L;
        u1 u1Var = u1.f434591n;
        m1 m1Var = m1.f434097d;
        long integer2 = finderObject2.getLiveInfo() != null ? r9.getInteger(2) : 0L;
        LiveHybridOpenNativeLiveRoom openLiveRoom3 = params.getOpenLiveRoom();
        ((h0) qaVar).aa(new t0(id6, j16, username2 == null ? "" : username2, jLongValue, integer, u1Var, "354", integer2, 0L, null, null, 0, "", "", (openLiveRoom3 == null || (chnlExtra2 = openLiveRoom3.getChnlExtra()) == null) ? "" : chnlExtra2, null, finderObject2, 34560, null), null);
        zg0 zg0Var = new zg0();
        zg0Var.set(0, zg0Var.getString(0));
        zg0Var.set(1, "");
        zg0Var.set(2, Boolean.FALSE);
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, 1);
        mx3 mx3Var = new mx3();
        mx3Var.set(1, Integer.valueOf(Integer.parseInt("354")));
        String nickname = finderObject2.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        mx3Var.set(2, nickname);
        zg0Var.set(6, mx3Var);
        Intent intent = new Intent();
        LiveHybridOpenNativeLiveRoom openLiveRoom4 = params.getOpenLiveRoom();
        if (openLiveRoom4 == null || (chnlExtra = openLiveRoom4.getChnlExtra()) == null) {
            chnlExtra = "";
        }
        intent.putExtra("key_chnl_extra", chnlExtra);
        ((f1) ((e0) n0.c(e0.class))).ma(this.f308931d, intent, b0.c(finderObject2), 0, zg0Var, null);
    }
}
