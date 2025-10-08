package bs0;

import com.tencent.maas.model.MJLyricInfo;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.mj_template.album_template.multi_template.MMMusicManager;
import j1.p4;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MMMusicManager f17599d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(MMMusicManager mMMusicManager) {
        super(0);
        this.f17599d = mMMusicManager;
    }

    @Override // di5.a
    public Object invoke() {
        MJLyricInfo[] lyricObjs = ((MJMusicInfo) ((p4) this.f17599d.f65639g).getValue()).getLyricObjs();
        if (lyricObjs == null) {
            return ph5.p0.f327427d;
        }
        ArrayList arrayList = new ArrayList(lyricObjs.length);
        for (MJLyricInfo mJLyricInfo : lyricObjs) {
            if (mJLyricInfo == null) {
                mJLyricInfo = null;
            }
            String content = mJLyricInfo != null ? mJLyricInfo.getContent() : null;
            if (content == null) {
                content = "";
            }
            arrayList.add(content);
        }
        return arrayList;
    }
}
