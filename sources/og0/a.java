package og0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: classes8.dex */
public abstract class a extends mg0.c {

    /* renamed from: b */
    public org.tensorflow.lite.d f319448b;

    /* renamed from: c */
    public boolean f319449c;

    public a(kg0.a aVar) {
        this.f304854a = aVar;
    }

    @Override // mg0.c
    public boolean a() throws IOException {
        boolean z16 = false;
        if (!lg0.c.a()) {
            m2.e("Kara.BasePredict", "PredictEnv not init", null);
            return false;
        }
        if (!((z.f182626k || tf0.a.a()) && x8.O(qy1.d.g().j("clicfg_plugin_kara_predict_open", "1", false, true), 1) != 0)) {
            m2.e("Kara.BasePredict", "init error", null);
            return false;
        }
        try {
            z7 z7VarA = z7.a(this.f304854a.c());
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(z7VarA.toString(), "rw");
                MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, randomAccessFile.getFilePointer(), randomAccessFile.length() + randomAccessFile.getFilePointer());
                m2.j("Kara.BasePredict", "get mappedByteBuffer succ", null);
                this.f319448b = new org.tensorflow.lite.d(map.asReadOnlyBuffer());
                m2.j("Kara.BasePredict", "get Interpreter succ", null);
                z16 = true;
            } else {
                m2.e("Kara.BasePredict", "model file not exists:" + this.f304854a.c(), null);
            }
        } catch (Exception e16) {
            m2.e("Kara.BasePredict", "load model error!", null);
            m2.n("Kara.BasePredict", e16, "", new Object[0]);
        }
        this.f319449c = z16;
        return z16;
    }

    @Override // mg0.c
    public boolean b() {
        return this.f319449c;
    }

    @Override // mg0.c
    public void d() {
        synchronized (this) {
            org.tensorflow.lite.d dVar = this.f319448b;
            if (dVar != null) {
                dVar.close();
                this.f319448b = null;
            }
        }
    }
}
