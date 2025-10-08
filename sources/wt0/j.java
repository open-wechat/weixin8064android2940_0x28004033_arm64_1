package wt0;

import com.tencent.mm.vfs.w6;
import java.io.BufferedOutputStream;
import java.io.OutputStream;

/* loaded from: classes8.dex */
public class j extends BufferedOutputStream {

    /* renamed from: d */
    public final /* synthetic */ String f417032d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, OutputStream outputStream, String str) {
        super(outputStream);
        this.f417032d = str;
    }

    @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public synchronized void flush() {
        super.flush();
        w6.h(this.f417032d);
    }
}
