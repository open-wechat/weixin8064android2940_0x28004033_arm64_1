package ma3;

import com.tencent.qqmusic.mediaplayer.upstream.IDataSource;
import com.tencent.qqmusic.mediaplayer.upstream.IDataSourceFactory;
import com.tencent.qqmusic.mediaplayer.upstream.INativeDataSource;
import java.nio.ByteBuffer;
import yt0.f;

/* loaded from: classes8.dex */
public class c implements IDataSourceFactory {

    /* renamed from: a, reason: collision with root package name */
    public final f f303706a;

    /* renamed from: b, reason: collision with root package name */
    public final ByteBuffer f303707b;

    /* renamed from: c, reason: collision with root package name */
    public final String f303708c;

    public c(f fVar) {
        this.f303706a = fVar;
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSourceFactory
    public IDataSource createDataSource() {
        ByteBuffer byteBuffer = this.f303707b;
        return byteBuffer != null ? new a(byteBuffer, this.f303708c) : new b(this.f303706a);
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSourceFactory
    public INativeDataSource createNativeDataSource() {
        return null;
    }

    public c(ByteBuffer byteBuffer, String str) {
        this.f303707b = byteBuffer;
        this.f303708c = str;
    }
}
