package wm4;

import com.tencent.thumbplayer.core.common.TPPixelFormat;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class r3 {

    /* renamed from: a, reason: collision with root package name */
    public static final r3 f393915a = new r3();

    /* renamed from: b, reason: collision with root package name */
    public static final List f393916b = ph5.c0.i("MODEL_FACE_ALIGNMENT", "MODEL_FACE_DETECT", "MODEL_FACE_OCCULASIONSEG", "MODEL_FACE_OCCULASIONSEG_TINY", "MODEL_HAND", "MODEL_PORTRAITSEGMENT", "MODEL_PORTRAITSEGMENT_MINI", "MODEL_FACE3D_XBIN", "MODEL_LUA_SCRIPT", "MODEL_BODY_POSE", "MODEL_SKINSEGMENT", "MODEL_HAIRSEGMENT");

    /* renamed from: c, reason: collision with root package name */
    public static final Map f393917c;

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f393918d;

    static {
        ph5.c0.i("MODEL_FACE_ALIGNMENT", "MODEL_FACE_DETECT", "MODEL_FACE_OCCULASIONSEG", "MODEL_PORTRAITSEGMENT", "MODEL_FACE3D_XBIN", "MODEL_FACE3D_PARAMS", "MODEL_LUA_SCRIPT");
        Map mapJ = ph5.c1.j(new oh5.l("MODEL_FACE_ALIGNMENT", 113), new oh5.l("MODEL_FACE_DETECT", 114), new oh5.l("MODEL_HAND", 115), new oh5.l("MODEL_FACE_OCCULASIONSEG", 116), new oh5.l("MODEL_PORTRAITSEGMENT", 117), new oh5.l("MODEL_FACE3D_XBIN", 118), new oh5.l("MODEL_FACE3D_PARAMS", 119), new oh5.l("MODEL_FACE_FEATURE", 120), new oh5.l("MODEL_CHAT_CLS_MODEL", 121), new oh5.l("MODEL_CHAT_CLS_MAP", 122), new oh5.l("MODEL_OCR_DET", 123), new oh5.l("MODEL_OCR_CODECLS", 171), new oh5.l("MODEL_OCR_REC_MODEL", 124), new oh5.l("MODEL_OCR_REC_MAP", 125), new oh5.l("MODEL_CERT_DET", 183), new oh5.l("MODEL_VIDEO_CLIPPING_FEATURE", 126), new oh5.l("MODEL_EXPRESSION_HIGHLIGHT", 127), new oh5.l("MODEL_PORTRAITSEGMENT_MINI", 128), new oh5.l("MODEL_AUDIO_CNN", 130), new oh5.l("MODEL_VIDEO_CLASSIFICATION", 131), new oh5.l("MODEL_VIDEO_IMG_CLASSIFICATION", 132), new oh5.l("MODEL_VIDEO_IMG_FEAT", 133), new oh5.l("MODEL_MOBILE_POLICY_DB", 134), new oh5.l("MODEL_LUA_SCRIPT", 135), new oh5.l("MODEL_PRETRAIN_IMAGE_FEATURE", 136), new oh5.l("MODEL_OSD_BACKBONE", 138), new oh5.l("MODEL_OSD_HEAD", 139), new oh5.l("MODEL_VIDEO_HIGHLIGHT", 140), new oh5.l("MODEL_OSD", 147), new oh5.l("MODEL_OSD_FEATURES", 148), new oh5.l("MODEL_CSC_DET", Integer.valueOf(ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS)), new oh5.l("MODEL_SCAN_CLS", 154), new oh5.l("MODEL_BODY_POSE", Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.pay.u1.CTRL_INDEX)), new oh5.l("MODEL_VIO_CONFIG", 152), new oh5.l("MODEL_HAND_POSE3D", 161), new oh5.l("MODEL_BODY_POSE3D", 162), new oh5.l("MODEL_FACE_OCCULASIONSEG_TINY", 157), new oh5.l("MODEL_AUDIO_PREPARE", 163), new oh5.l("MODEL_AUDIO_TASK_AUDIO_FEAT", 164), new oh5.l("MODEL_AUDIO_TASK_FUSION", 165), new oh5.l("MODEL_AUDIO_TASK_IMAGE_FEAT", 166), new oh5.l("MODEL_SKINSEGMENT", Integer.valueOf(x61.r0.CTRL_INDEX)), new oh5.l("MODEL_DEPTH", Integer.valueOf(TPPixelFormat.TP_PIX_FMT_MEDIACODEC)), new oh5.l("MODEL_FACEATTR", 170), new oh5.l("MODEL_MMFG1", Integer.valueOf(e41.t.CTRL_INDEX)), new oh5.l("MODEL_MMFG2", 174), new oh5.l("MODEL_PRETRAIN_IMAGE_FEATURE_NEWLIFE", 176), new oh5.l("MODEL_VIDEO_BGM_FEATURE", 177), new oh5.l("MODEL_DEPTH_SETTING", 178), new oh5.l("MODEL_SHOE", 175), new oh5.l("MODEL_LEGSEGMENT", 179), new oh5.l("MODEL_HAIRSEGMENT", 180), new oh5.l("MODEL_DEPTH_MAAS", 181), new oh5.l("MODEL_HEADSEGMENT", 186), new oh5.l("MODEL_SODSEGMENT", 185), new oh5.l("MODEL_ASR_NNVAD", 191), new oh5.l("MODEL_TING_AUDIO_CLS", 192), new oh5.l("MODEL_OCR_CARD", 193), new oh5.l("MODEL_VIDEO_BGM_FEATURE_SPH", 201), new oh5.l("MODEL_FACE3D_BFM_XBIN", 203), new oh5.l("MODEL_FACE_RECONSTRUCTION", 204), new oh5.l("MODEL_PET_ALIGNMENT", 205), new oh5.l("MODEL_DIRT_DET", 207), new oh5.l("MODEL_OCR_IDCARD", 208), new oh5.l("MODEL_PROFILE_EXTRACTOR", 209), new oh5.l("MODEL_VGPT_DET", 210), new oh5.l("MODEL_VGPT_SEG", 211), new oh5.l("MODEL_VGPT_SOT", 212), new oh5.l("MODEL_WEVISION2_CFG", Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX)), new oh5.l("MODEL_WECLIP_FEATURE", 217), new oh5.l("MODEL_GAN_BEAUTY", 218), new oh5.l("MODEL_SKINSEGMENT_LARGE", 219), new oh5.l("MODEL_PORTRAITSEGMENT_MEDIUM", 220));
        f393917c = mapJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapJ.entrySet()) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), (String) entry.getKey());
        }
        f393918d = linkedHashMap;
        ph5.n0.Q0(f393917c.values());
    }

    public static Map a(r3 r3Var, List keyArray, boolean z16, lc0.u appScene, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            keyArray = f393916b;
        }
        if ((i16 & 4) != 0) {
            appScene = lc0.u.f297418p;
        }
        r3Var.getClass();
        kotlin.jvm.internal.o.g(keyArray, "keyArray");
        kotlin.jvm.internal.o.g(appScene, "appScene");
        List listT0 = ph5.n0.T0(keyArray);
        HashMap map = new HashMap();
        ((kc0.k) ((lc0.a0) bv4.n0.c(lc0.a0.class))).getClass();
        String strF = a3.f393682a.f("MODEL_FACE3D_PARAMS");
        if (strF != null) {
            map.put("MODEL_FACE3D_PARAMS", strF);
        }
        if (ph5.z.y0(new lc0.u[]{lc0.u.f297412g, lc0.u.f297413h}).contains(appScene)) {
            ((ArrayList) listT0).add("MODEL_HEADSEGMENT");
        }
        Iterator it = ((ArrayList) listT0).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ((kc0.k) ((lc0.a0) bv4.n0.c(lc0.a0.class))).getClass();
            String strF2 = a3.f393682a.f(str);
            if (strF2 != null) {
                map.put(str, strF2);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WeVisModelUtil", "getModelMap: " + str + " not exist", null);
            }
        }
        if (appScene == lc0.u.f297414i || appScene == lc0.u.f297410e) {
            map.remove("MODEL_FACE3D_XBIN");
            map.remove("MODEL_HAND");
            map.remove("MODEL_LUA_SCRIPT");
        }
        if (appScene != lc0.u.f297413h && appScene != lc0.u.f297412g) {
            map.remove("MODEL_SKINSEGMENT");
            map.remove("MODEL_FACE_OCCULASIONSEG");
            map.remove("MODEL_FACE_OCCULASIONSEG_TINY");
            map.remove("MODEL_BODY_POSE");
        }
        return map;
    }
}
