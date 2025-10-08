package nr2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.TPPlayerFactory;
import com.tencent.thumbplayer.api.TPPlayerMgr;
import com.tencent.thumbplayer.api.TPVideoInfo;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class v implements s0 {

    /* renamed from: o */
    public static Boolean f313508o = Boolean.FALSE;

    /* renamed from: a */
    public final String f313509a;

    /* renamed from: b */
    public final Context f313510b;

    /* renamed from: c */
    public ITPPlayer f313511c;

    /* renamed from: d */
    public String f313512d;

    /* renamed from: e */
    public t0 f313513e;

    /* renamed from: f */
    public String f313514f;

    /* renamed from: g */
    public long f313515g;

    /* renamed from: h */
    public final String f313516h;

    /* renamed from: i */
    public String f313517i;

    /* renamed from: j */
    public int f313518j;

    /* renamed from: k */
    public boolean f313519k;

    /* renamed from: l */
    public long f313520l;

    /* renamed from: m */
    public long f313521m;

    /* renamed from: n */
    public e4 f313522n;

    public v(Context _context, String _path) {
        kotlin.jvm.internal.o.g(_context, "_context");
        kotlin.jvm.internal.o.g(_path, "_path");
        this.f313509a = "MicroMsg.FlutterVideoPlayer";
        this.f313514f = "";
        this.f313510b = _context;
        this.f313516h = _path;
        ((rd5.t0) rd5.t0.f344539d).B(new m(this));
        Boolean bool = f313508o;
        kotlin.jvm.internal.o.d(bool);
        if (!bool.booleanValue()) {
            f313508o = Boolean.TRUE;
            TPPlayerMgr.initSdk(_context, "60303", 1);
            TPPlayerMgr.setProxyEnable(true);
            TPPlayerMgr.setProxyServiceType(100);
        }
        ITPPlayer iTPPlayerCreateTPPlayer = TPPlayerFactory.createTPPlayer(_context);
        this.f313511c = iTPPlayerCreateTPPlayer;
        if (iTPPlayerCreateTPPlayer != null) {
            iTPPlayerCreateTPPlayer.setOnPreparedListener(new p(this));
        }
        ITPPlayer iTPPlayer = this.f313511c;
        if (iTPPlayer != null) {
            iTPPlayer.setOnErrorListener(new q(this));
        }
        ITPPlayer iTPPlayer2 = this.f313511c;
        if (iTPPlayer2 != null) {
            iTPPlayer2.setOnCompletionListener(new r(this));
        }
        ITPPlayer iTPPlayer3 = this.f313511c;
        if (iTPPlayer3 != null) {
            iTPPlayer3.setOnSeekCompleteListener(new s(this));
        }
        ITPPlayer iTPPlayer4 = this.f313511c;
        if (iTPPlayer4 != null) {
            iTPPlayer4.setOnPlayerStateChangeListener(new t(this));
        }
        ITPPlayer iTPPlayer5 = this.f313511c;
        if (iTPPlayer5 != null) {
            iTPPlayer5.setOnInfoListener(new u(this));
        }
    }

    public boolean a() {
        String str = this.f313517i;
        kotlin.jvm.internal.o.d(str);
        String str2 = this.f313516h;
        kotlin.jvm.internal.o.d(str2);
        o oVar = new o(this, str, str2);
        ITPPlayer iTPPlayer = this.f313511c;
        if (iTPPlayer != null) {
            iTPPlayer.enableTPAssetResourceLoader(oVar);
        }
        if (this.f313518j >= 3) {
            return true;
        }
        y yVarA = y.f313530d.a();
        f fVarA = yVarA.f313533b.a(this.f313517i);
        TPVideoInfo.Builder builder = new TPVideoInfo.Builder();
        builder.fileId(this.f313517i);
        ITPPlayer iTPPlayer2 = this.f313511c;
        if (iTPPlayer2 != null) {
            iTPPlayer2.setVideoInfo(builder.build());
        }
        if (fVarA.f313442d) {
            ITPPlayer iTPPlayer3 = this.f313511c;
            if (iTPPlayer3 != null) {
                iTPPlayer3.setDataSource(fVarA.f313443e);
            }
        } else {
            HashMap map = new HashMap();
            map.put("referer", this.f313514f);
            ITPPlayer iTPPlayer4 = this.f313511c;
            if (iTPPlayer4 != null) {
                iTPPlayer4.setDataSource(this.f313512d, map);
            }
        }
        ITPPlayer iTPPlayer5 = this.f313511c;
        if (iTPPlayer5 == null) {
            return true;
        }
        iTPPlayer5.prepareAsync();
        return true;
    }

    public void b() {
        Objects.toString(this.f313511c);
        if (this.f313518j == 5) {
            Objects.toString(this.f313511c);
            return;
        }
        ITPPlayer iTPPlayer = this.f313511c;
        if (iTPPlayer != null) {
            iTPPlayer.resumeDownload();
        }
        ITPPlayer iTPPlayer2 = this.f313511c;
        if (iTPPlayer2 != null) {
            iTPPlayer2.start();
        }
    }
}
