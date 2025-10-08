package com.tencent.mm.plugin.favorite.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMusicVideoObject;
import com.tencent.mm.opensdk.modelmsg.WXMusicVipInfo;
import com.tencent.mm.plugin.fav.ui.a0;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import d12.b;
import iv0.m;
import java.security.NoSuchAlgorithmException;
import nt0.w1;
import rj.k;
import tw4.a;
import vz1.d2;
import vz1.o1;
import vz1.r1;
import wq4.al0;
import wq4.bm0;
import wq4.rh4;
import wq4.zk0;
import yz.q;
import zz.u;

@a(7)
/* loaded from: classes7.dex */
public class FavOpenApiEntry extends MMActivity {

    /* renamed from: p */
    public static final /* synthetic */ int f95973p = 0;

    /* renamed from: e */
    public Intent f95974e;

    /* renamed from: f */
    public Bundle f95975f;

    /* renamed from: g */
    public String f95976g;

    /* renamed from: h */
    public String f95977h;

    /* renamed from: i */
    public SendMessageToWX.Req f95978i;

    /* renamed from: m */
    public String f95979m;

    /* renamed from: n */
    public int f95980n = 0;

    /* renamed from: o */
    public final e4 f95981o = new e4(new b(this), true);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void K6(com.tencent.mm.plugin.favorite.ui.FavOpenApiEntry r29, com.tencent.mm.opensdk.modelmsg.WXMediaMessage r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.favorite.ui.FavOpenApiEntry.K6(com.tencent.mm.plugin.favorite.ui.FavOpenApiEntry, com.tencent.mm.opensdk.modelmsg.WXMediaMessage):void");
    }

    public final void L6(WXMediaMessage wXMediaMessage, String str) throws NoSuchAlgorithmException {
        WXMusicVideoObject wXMusicVideoObject = (WXMusicVideoObject) wXMediaMessage.mediaObject;
        d2 d2Var = new d2();
        d2Var.field_type = 21;
        N6(wXMediaMessage, d2Var);
        zk0 zk0Var = new zk0();
        zk0Var.R0(wXMediaMessage.title);
        zk0Var.p0(wXMediaMessage.description);
        O6(wXMediaMessage, zk0Var, d2Var.field_type);
        zk0Var.A0(true);
        zk0Var.k0(d2Var.field_type);
        zk0Var.N0(wXMusicVideoObject.musicUrl);
        zk0Var.L0(wXMusicVideoObject.musicDataUrl);
        zk0Var.G0(str);
        zk0Var.H0(wXMusicVideoObject.songLyric);
        rh4 rh4Var = new rh4();
        rh4Var.set(4, wXMusicVideoObject.singerName);
        rh4Var.set(5, wXMusicVideoObject.albumName);
        rh4Var.set(7, wXMusicVideoObject.musicGenre);
        rh4Var.set(8, Long.valueOf(wXMusicVideoObject.issueDate));
        rh4Var.set(9, wXMusicVideoObject.identification);
        rh4Var.set(10, Integer.valueOf(wXMusicVideoObject.duration));
        rh4Var.set(12, wXMusicVideoObject.musicOperationUrl);
        rh4Var.set(6, wXMediaMessage.messageExt);
        WXMusicVipInfo wXMusicVipInfo = wXMusicVideoObject.musicVipInfo;
        rh4Var.set(11, wXMusicVipInfo != null ? m.e(wXMusicVipInfo.musicId) : "");
        Object[] objArr = new Object[2];
        objArr[0] = wXMusicVideoObject.singerName;
        objArr[1] = Boolean.valueOf(wXMusicVideoObject.musicVipInfo != null);
        m2.j("MicroMsg.FavOpenApiEntry", "share music mv to fav, singerName:%s, musicVipInfo is valid:%b", objArr);
        al0 al0Var = new al0();
        al0Var.C = rh4Var;
        zk0Var.A1 = al0Var;
        d2Var.field_favProto.f410838f.add(zk0Var);
        P6(d2Var, wXMediaMessage);
        a0.a(d2Var);
    }

    public final zk0 M6(WXMediaMessage wXMediaMessage, String str, byte[] bArr, int i16) throws NoSuchAlgorithmException {
        zk0 zk0Var = new zk0();
        zk0Var.R0(wXMediaMessage.title);
        zk0Var.p0(wXMediaMessage.description);
        zk0Var.k0(i16);
        if (str != null) {
            zk0Var.V = str;
            zk0Var.l0(w6.o(str));
        } else {
            String strG = k.g(bArr);
            if (bArr.length >= 256) {
                zk0Var.v0(strG);
            } else {
                byte[] bArr2 = new byte[256];
                System.arraycopy(bArr, 0, bArr2, 0, 256);
                zk0Var.v0(k.g(bArr2));
            }
            zk0Var.t0(strG);
            zk0Var.u0(bArr.length);
            String string = zk0Var.toString();
            r4 r4Var = o1.f387406a;
            zk0Var.h0(r1.d(string, i16));
            ((q) ((u) n0.c(u.class))).getClass();
            w6.a(o1.x(zk0Var), bArr);
        }
        O6(wXMediaMessage, zk0Var, i16);
        return zk0Var;
    }

    public final void N6(WXMediaMessage wXMediaMessage, d2 d2Var) {
        d2Var.field_sourceType = 4;
        d2Var.field_favProto.p(wXMediaMessage.title);
        d2Var.field_favProto.e(wXMediaMessage.description);
    }

    public final void O6(WXMediaMessage wXMediaMessage, zk0 zk0Var, int i16) throws NoSuchAlgorithmException {
        byte[] bArr = wXMediaMessage.thumbData;
        if (bArr == null) {
            zk0Var.B0(true);
            return;
        }
        String strG = k.g(bArr);
        zk0Var.Q0(strG);
        byte[] bArr2 = wXMediaMessage.thumbData;
        if (bArr2.length >= 256) {
            zk0Var.P0(strG);
        } else {
            byte[] bArr3 = new byte[256];
            System.arraycopy(bArr2, 0, bArr3, 0, 256);
            zk0Var.P0(k.g(bArr3));
        }
        if (x8.K0(zk0Var.T)) {
            String string = zk0Var.toString();
            r4 r4Var = o1.f387406a;
            zk0Var.h0(r1.d(string, i16));
        }
        zk0Var.O0(wXMediaMessage.thumbData.length);
        w6.a(o1.U(zk0Var), wXMediaMessage.thumbData);
    }

    public final void P6(d2 d2Var, WXMediaMessage wXMediaMessage) {
        bm0 bm0Var = new bm0();
        bm0Var.b(this.f95976g);
        bm0Var.g(4);
        bm0Var.e(w1.s());
        bm0Var.j(w1.s());
        d2Var.field_fromUser = bm0Var.f395705f;
        d2Var.field_toUser = bm0Var.f395707h;
        d2Var.field_favProto.o(bm0Var);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        getWindow().addFlags(67108864);
        if (this.f95974e == null) {
            this.f95974e = getIntent();
        }
        Bundle extras = this.f95974e.getExtras();
        this.f95975f = extras;
        String string = extras.getString("SendAppMessageWrapper_AppId");
        this.f95976g = string;
        if (string == null) {
            this.f95976g = Uri.parse(this.f95975f.getString(ConstantsAPI.CONTENT)).getQueryParameter("appid");
        }
        SendMessageToWX.Req req = new SendMessageToWX.Req(this.f95975f);
        this.f95978i = req;
        if (req.scene != 2) {
            m2.e("MicroMsg.FavOpenApiEntry", "scene not WXSceneFavorite!", null);
            finish();
        } else {
            this.f95979m = getString(R.string.c__);
            this.f95977h = getString(R.string.bb4, o1.v(this, this.f95976g));
            this.f95981o.c(100L, 100L);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f95974e = intent;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
