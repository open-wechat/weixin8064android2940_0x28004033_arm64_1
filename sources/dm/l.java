package dm;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes14.dex */
public class l {
    public byte[] P;
    public byte[] S;
    public int V;
    public k X;

    /* renamed from: e */
    public boolean f214948e;

    /* renamed from: f */
    public j f214949f;
    public byte[] field_aes_aad;
    public byte[] field_aes_enc_key;
    public byte[] field_aes_nounce;
    public byte[] field_aes_tag;
    public String field_authKey;

    /* renamed from: m */
    public byte[] f214954m;

    /* renamed from: o */
    public byte[] f214956o;

    /* renamed from: p */
    public CdnLogic.FileInfo[] f214957p;

    /* renamed from: r1 */
    public long f214963r1;

    /* renamed from: d */
    public String f214947d = "task_default";
    public String field_talker = "";
    public String field_mediaId = "";
    public String field_fileId = "";
    public long field_totalLen = 0;
    public int field_wxamTotalLen = 0;
    public String field_aesKey = "";

    /* renamed from: g */
    public String f214950g = "";
    public int field_priority = 0;
    public boolean field_needStorage = false;
    public boolean field_isStreamMedia = false;
    public String field_videoFileId = "";
    public int field_arg = 0;
    public long field_lastProgressCallbackTime = 0;
    public long field_startTime = 0;
    public int field_appType = 0;
    public int field_bzScene = 0;

    /* renamed from: h */
    public int f214951h = 0;
    public int field_smallVideoFlag = 0;
    public boolean field_sendmsg_viacdn = false;
    public String field_wxmsgparam = "";
    public int field_chattype = 0;
    public boolean field_autostart = false;

    /* renamed from: i */
    public int f214952i = 0;
    public int field_limitrate = 0;
    public int field_advideoflag = 0;
    public boolean field_force_aeskeycdn = false;
    public boolean field_trysafecdn = false;
    public int field_largesvideo = 0;
    public int field_videosource = 0;
    public boolean field_isSilentTask = false;
    public boolean field_needCompressImage = false;
    public int field_requestVideoFormat = 1;
    public int[] field_supportFormats = {1};
    public int field_fileType = 0;
    public int field_fileFormat = 0;
    public String field_fullpath = "";
    public String field_filemd5 = "";
    public String field_midimgpath = "";
    public int field_midFileLength = 0;
    public int field_midFormat = 0;

    /* renamed from: n */
    public int f214955n = 0;
    public String field_thumbpath = "";
    public String field_signalQuality = "";
    public String field_snsScene = "";

    /* renamed from: q */
    public boolean f214960q = false;

    /* renamed from: r */
    public boolean f214962r = false;

    /* renamed from: s */
    public String f214964s = "";

    /* renamed from: t */
    public String f214966t = "";

    /* renamed from: u */
    public String f214968u = "";
    public boolean field_enable_hitcheck = true;
    public String field_fake_bigfile_signature = "";
    public String field_fake_bigfile_signature_aeskey = "";
    public String field_svr_signature = "";
    public boolean field_onlycheckexist = false;

    /* renamed from: v */
    public int f214969v = -1;

    /* renamed from: w */
    public int f214970w = -1;
    public int field_preloadRatio = 30;

    /* renamed from: x */
    public long f214971x = 0;

    /* renamed from: y */
    public boolean f214973y = false;

    /* renamed from: z */
    public String f214975z = "";
    public int A = 0;
    public int B = 0;
    public boolean C = true;
    public int D = 5;
    public boolean E = false;
    public boolean F = false;
    public boolean G = false;
    public boolean H = false;
    public String I = "";

    /* renamed from: J */
    public Map f214946J = null;
    public boolean K = false;
    public String L = "";
    public boolean M = true;
    public String N = "";
    public int Q = 0;
    public boolean R = false;
    public String T = "";
    public long U = 0;
    public int W = 1;
    public int Y = 1;
    public int Z = 1;

    /* renamed from: p0 */
    public boolean f214958p0 = false;

    /* renamed from: x0 */
    public int f214972x0 = 0;

    /* renamed from: y0 */
    public int f214974y0 = 5;

    /* renamed from: l1 */
    public int f214953l1 = 0;

    /* renamed from: p1 */
    public int f214959p1 = 0;

    /* renamed from: q1 */
    public int f214961q1 = 0;

    /* renamed from: s1 */
    public boolean f214965s1 = false;

    /* renamed from: t1 */
    public boolean f214967t1 = false;

    public boolean h() {
        return this.W == 1;
    }

    public boolean i() {
        return this.W == 2;
    }

    public void j(String str, Map map) {
        StringBuilder sb6 = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            sb6.append(String.format("%s:%s\r\n", entry.getKey(), entry.getValue()));
        }
        String string = sb6.toString();
        if (x8.K0(string)) {
            return;
        }
        this.N = string;
        m2.j(str, "setCustomHeader %s", string);
    }
}
