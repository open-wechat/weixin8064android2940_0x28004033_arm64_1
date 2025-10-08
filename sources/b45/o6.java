package b45;

import com.tencent.mm.opensdk.modelmsg.WXMusicVideoObject;

/* loaded from: classes7.dex */
public final class o6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXMusicVideoObject f12237d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f12238e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(WXMusicVideoObject wXMusicVideoObject, di5.l lVar) {
        super(2);
        this.f12237d = wXMusicVideoObject;
        this.f12238e = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        if (iIntValue == 2) {
            this.f12237d.hdAlbumThumbFilePath = str;
        }
        this.f12238e.invoke(Integer.valueOf(iIntValue));
        return oh5.f0.f319900a;
    }
}
