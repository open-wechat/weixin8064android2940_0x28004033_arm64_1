package qq;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class g extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f338860d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f338861e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(IEmojiInfo iEmojiInfo, j jVar) {
        super(1);
        this.f338860d = iEmojiInfo;
        this.f338861e = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        j jVar = this.f338861e;
        IEmojiInfo iEmojiInfo = this.f338860d;
        if (zBooleanValue) {
            m2.j("EmoticonThumbImageMgr", "downloaded origin emoticon. start gen thumb. md5: " + iEmojiInfo.getMd5(), null);
            kotlinx.coroutines.l.d(y0.a(p1.f293216c), null, null, new f(iEmojiInfo, jVar, null), 3, null);
        } else {
            m2.e("EmoticonThumbImageMgr", "failed to download origin emoticon. md5: " + iEmojiInfo.getMd5(), null);
            jVar.b();
        }
        return f0.f319900a;
    }
}
