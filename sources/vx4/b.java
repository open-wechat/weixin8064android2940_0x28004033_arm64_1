package vx4;

import android.os.Bundle;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.HashSet;
import java.util.Set;
import ji1.a0;
import ji1.m;
import ji1.n;
import wh1.w;

/* loaded from: classes6.dex */
public class b extends m4 implements c {

    /* renamed from: x */
    public static final Set f387145x;

    /* renamed from: y */
    public static boolean f387146y;

    /* renamed from: z */
    public static long f387147z;

    /* renamed from: v */
    public String f387148v;

    /* renamed from: w */
    public int f387149w;

    static {
        HashSet hashSet = new HashSet();
        f387145x = hashSet;
        hashSet.add("app_type");
        hashSet.add("app_media_id");
        hashSet.add("app_msg_id");
        hashSet.add("app_show_share");
        hashSet.add(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        hashSet.add("msg_talker");
        f387146y = false;
        f387147z = 0L;
    }

    public b(w wVar) {
        super(wVar);
        this.f387148v = "";
        this.f387149w = 0;
    }

    public static boolean w2(String str) {
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.B(z2VarO.f199953b);
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean C1() {
        return x8.K0(this.f387148v) || w6.k(this.f387148v);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void O1() {
        m2.j("MicroMsg.FilesFloatBall.FilesPageFloatBallHelper", "onReceivedBallInfoRemovedEvent, filePath:%s", this.f387148v);
        q2();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        m2.j("MicroMsg.FilesFloatBall.FilesPageFloatBallHelper", "onReceivedFinishWhenSwitchBallEvent, filePath:%s", this.f387148v);
        this.f87783u = false;
        w wVar = this.f87776n;
        if (wVar == null || wVar.getActivity() == null) {
            return;
        }
        wVar.getActivity().finish();
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean t1() {
        return true;
    }

    public void x2(String str, String str2, int i16, boolean z16) {
        m2.j("MicroMsg.FilesFloatBall.FilesPageFloatBallHelper", "onCreate, filePath:%s fileExt:%s sence:%s", str, str2, Integer.valueOf(i16));
        this.f387148v = str;
        this.f387149w = i16;
        x(4, n.c(str));
        U1(1);
        A1().f87673f = 4;
        A1().f87672e = this.f387149w;
        G0();
        Bundle bundle = this.f87720d.G;
        if (bundle != null) {
            bundle.putString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, str);
            if (!z16) {
                this.f87720d.G.putBoolean("ifAppAttachDownloadUI", false);
                this.f87720d.G.putString("fileExt", str2);
                this.f87720d.G.putInt("sence", Integer.valueOf(i16).intValue());
                G0();
                return;
            }
            w wVar = this.f87776n;
            if (wVar.getIntent() != null) {
                m.c(wVar.getIntent(), this.f87720d.G, f387145x);
                this.f87720d.G.putBoolean("ifAppAttachDownloadUI", true);
                G0();
            }
        }
    }

    public void y2(String str, String str2) {
        Boolean bool = ji1.w.f280213a;
        Integer numB = a0.b(str);
        if (numB == null) {
            numB = a0.b(Platform.UNKNOWN);
        }
        this.f87720d.f87648u = numB.intValue();
        if (x8.K0(this.f87720d.f87651x)) {
            this.f87720d.f87651x = str2;
        }
        G0();
    }
}
