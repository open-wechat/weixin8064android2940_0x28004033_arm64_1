package fl3;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f f231342d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(1);
        this.f231342d = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) this.f231342d.f231351d.get(((Number) obj).intValue())).intValue();
        return new g(iIntValue, FFmpegMetadataRetriever.METADATA_KEY_TITLE + iIntValue);
    }
}
