package jf0;

import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public class f implements Externalizable {

    /* renamed from: d */
    public String f279594d = "";

    /* renamed from: e */
    public String f279595e = "";

    /* renamed from: f */
    public String f279596f = "";

    /* renamed from: g */
    public boolean f279597g = false;

    /* renamed from: h */
    public int f279598h = 0;

    /* renamed from: i */
    public int f279599i = 0;

    /* renamed from: m */
    public long f279600m = 0;

    /* renamed from: n */
    public long f279601n = 0;

    /* renamed from: o */
    public AtomicInteger f279602o = new AtomicInteger(0);

    public f(a aVar) {
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) {
        synchronized (g.f279607e) {
            this.f279594d = objectInput.readUTF();
            this.f279595e = objectInput.readUTF();
            this.f279598h = objectInput.readInt();
            this.f279599i = objectInput.readInt();
            this.f279600m = objectInput.readLong();
            this.f279596f = "";
            this.f279597g = false;
            this.f279601n = 0L;
            this.f279602o = new AtomicInteger(0);
        }
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) {
        synchronized (g.f279607e) {
            objectOutput.writeUTF(this.f279594d);
            objectOutput.writeUTF(this.f279595e);
            objectOutput.writeInt(this.f279598h);
            objectOutput.writeInt(this.f279599i);
            objectOutput.writeLong(this.f279600m);
        }
    }
}
