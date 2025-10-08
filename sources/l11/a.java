package l11;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkg$Info;
import com.tencent.mm.vfs.r6;
import java.io.Closeable;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.Map;

/* loaded from: classes8.dex */
public interface a extends Closeable {
    boolean H(WxaPkg$Info wxaPkg$Info);

    int R0();

    boolean g(FileChannel fileChannel);

    int o();

    InputStream p1(WxaPkg$Info wxaPkg$Info);

    Map w(FileChannel fileChannel, r6 r6Var);
}
