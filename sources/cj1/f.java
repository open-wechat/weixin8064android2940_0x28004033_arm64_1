package cj1;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;

/* loaded from: classes10.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final long f24001a;

    /* renamed from: b, reason: collision with root package name */
    public final long f24002b;

    /* renamed from: c, reason: collision with root package name */
    public h f24003c = null;

    /* renamed from: d, reason: collision with root package name */
    public i f24004d = null;

    /* renamed from: e, reason: collision with root package name */
    public j f24005e = null;

    /* renamed from: f, reason: collision with root package name */
    public final BluetoothDevice f24006f;

    public f(long j16) {
        this.f24001a = j16;
        this.f24002b = j16;
        this.f24006f = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(ew1.i.f(j16));
    }

    public void a() throws IOException {
        m2.j("MicroMsg.exdevice.BluetoothChatSession", "disconnect", null);
        h hVar = this.f24003c;
        if (hVar != null) {
            hVar.a();
            this.f24003c = null;
        }
        i iVar = this.f24004d;
        if (iVar != null) {
            iVar.a();
            this.f24004d = null;
        }
        j jVar = this.f24005e;
        if (jVar != null) {
            jVar.f24020d = null;
            jVar.f24026m = true;
            synchronized (jVar) {
                jVar.notify();
            }
            jVar.f24023g.clear();
            jVar.f24022f.clear();
            this.f24005e = null;
        }
    }
}
