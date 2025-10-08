package com.tencent.pigeon.biz_base;

import com.tencent.tinker.loader.shareutil.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/pigeon/biz_base/MagicBrandServiceCreateScene;", "", ShareConstants.DEXMODE_RAW, "", "(Ljava/lang/String;II)V", "getRaw", "()I", "NONE", "CREATE_BY_RECEIVE_AD_BRAND_SERVICE_MSG_OUT_OF_BOX", "CREATE_BY_RECEIVE_BRAND_SERVICE_MSG_OUT_OF_BOX", "CREATE_BY_HAS_AD_BRAND_SERVICE_MSG_FIRST_PAGE", "CREATE_BY_HAS_AD_BRAND_SERVICE_MSG_NEXT_PAGE", "CREATE_BY_HAS_BRAND_SERVICE_MSG_FIRST_PAGE", "CREATE_BY_HAS_BRAND_SERVICE_MSG_NEXT_PAGE", "CREATE_BY_BRAND_SERVICE_BOX_CLICK", "CREATE_BY_BRAND_SERVICE_PRE_LAYOUT", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class MagicBrandServiceCreateScene {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ MagicBrandServiceCreateScene[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int raw;
    public static final MagicBrandServiceCreateScene NONE = new MagicBrandServiceCreateScene("NONE", 0, 0);
    public static final MagicBrandServiceCreateScene CREATE_BY_RECEIVE_AD_BRAND_SERVICE_MSG_OUT_OF_BOX = new MagicBrandServiceCreateScene("CREATE_BY_RECEIVE_AD_BRAND_SERVICE_MSG_OUT_OF_BOX", 1, 1);
    public static final MagicBrandServiceCreateScene CREATE_BY_RECEIVE_BRAND_SERVICE_MSG_OUT_OF_BOX = new MagicBrandServiceCreateScene("CREATE_BY_RECEIVE_BRAND_SERVICE_MSG_OUT_OF_BOX", 2, 2);
    public static final MagicBrandServiceCreateScene CREATE_BY_HAS_AD_BRAND_SERVICE_MSG_FIRST_PAGE = new MagicBrandServiceCreateScene("CREATE_BY_HAS_AD_BRAND_SERVICE_MSG_FIRST_PAGE", 3, 3);
    public static final MagicBrandServiceCreateScene CREATE_BY_HAS_AD_BRAND_SERVICE_MSG_NEXT_PAGE = new MagicBrandServiceCreateScene("CREATE_BY_HAS_AD_BRAND_SERVICE_MSG_NEXT_PAGE", 4, 4);
    public static final MagicBrandServiceCreateScene CREATE_BY_HAS_BRAND_SERVICE_MSG_FIRST_PAGE = new MagicBrandServiceCreateScene("CREATE_BY_HAS_BRAND_SERVICE_MSG_FIRST_PAGE", 5, 5);
    public static final MagicBrandServiceCreateScene CREATE_BY_HAS_BRAND_SERVICE_MSG_NEXT_PAGE = new MagicBrandServiceCreateScene("CREATE_BY_HAS_BRAND_SERVICE_MSG_NEXT_PAGE", 6, 6);
    public static final MagicBrandServiceCreateScene CREATE_BY_BRAND_SERVICE_BOX_CLICK = new MagicBrandServiceCreateScene("CREATE_BY_BRAND_SERVICE_BOX_CLICK", 7, 7);
    public static final MagicBrandServiceCreateScene CREATE_BY_BRAND_SERVICE_PRE_LAYOUT = new MagicBrandServiceCreateScene("CREATE_BY_BRAND_SERVICE_PRE_LAYOUT", 8, 8);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/MagicBrandServiceCreateScene$Companion;", "", "()V", "ofRaw", "Lcom/tencent/pigeon/biz_base/MagicBrandServiceCreateScene;", ShareConstants.DEXMODE_RAW, "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MagicBrandServiceCreateScene ofRaw(int raw) {
            for (MagicBrandServiceCreateScene magicBrandServiceCreateScene : MagicBrandServiceCreateScene.values()) {
                if (magicBrandServiceCreateScene.getRaw() == raw) {
                    return magicBrandServiceCreateScene;
                }
            }
            return null;
        }
    }

    private static final /* synthetic */ MagicBrandServiceCreateScene[] $values() {
        return new MagicBrandServiceCreateScene[]{NONE, CREATE_BY_RECEIVE_AD_BRAND_SERVICE_MSG_OUT_OF_BOX, CREATE_BY_RECEIVE_BRAND_SERVICE_MSG_OUT_OF_BOX, CREATE_BY_HAS_AD_BRAND_SERVICE_MSG_FIRST_PAGE, CREATE_BY_HAS_AD_BRAND_SERVICE_MSG_NEXT_PAGE, CREATE_BY_HAS_BRAND_SERVICE_MSG_FIRST_PAGE, CREATE_BY_HAS_BRAND_SERVICE_MSG_NEXT_PAGE, CREATE_BY_BRAND_SERVICE_BOX_CLICK, CREATE_BY_BRAND_SERVICE_PRE_LAYOUT};
    }

    static {
        MagicBrandServiceCreateScene[] magicBrandServiceCreateSceneArr$values = $values();
        $VALUES = magicBrandServiceCreateSceneArr$values;
        $ENTRIES = b.a(magicBrandServiceCreateSceneArr$values);
        INSTANCE = new Companion(null);
    }

    private MagicBrandServiceCreateScene(String str, int i16, int i17) {
        this.raw = i17;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static MagicBrandServiceCreateScene valueOf(String str) {
        return (MagicBrandServiceCreateScene) Enum.valueOf(MagicBrandServiceCreateScene.class, str);
    }

    public static MagicBrandServiceCreateScene[] values() {
        return (MagicBrandServiceCreateScene[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
