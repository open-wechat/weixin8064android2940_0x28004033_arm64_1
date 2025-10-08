package a11;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.HashMap;
import rg0.j1;

@cv4.b
/* loaded from: classes8.dex */
public class b extends w {

    /* renamed from: d, reason: collision with root package name */
    public a f426d;

    /* renamed from: e, reason: collision with root package name */
    public String f427e = null;

    static {
        new HashMap();
    }

    public static b aa() {
        return (b) n0.c(b.class);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) throws IOException {
        m2.j("MicroMsg.AiStorageLogic", "init  [%s] [%s]", j1.u().h(), j1.u().e());
        this.f427e = j1.u().e() + "aimodel/";
        String[] strArr = {this.f427e, this.f427e + "aifinder/"};
        for (int i16 = 0; i16 < 2; i16++) {
            String str = strArr[i16];
            w6.v(str);
            w6.u(str);
        }
        this.f426d = new a();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
    }
}
