package od4;

import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public class n {

    /* renamed from: a */
    public boolean f318838a;

    /* renamed from: b */
    public boolean f318839b;

    /* renamed from: c */
    public boolean f318840c;

    /* renamed from: d */
    public m f318841d;

    public n(d dVar) {
    }

    public synchronized void a(GL10 gl10) {
        if (!this.f318839b) {
            if (!this.f318838a) {
                this.f318838a = true;
            }
            this.f318840c = !gl10.glGetString(7937).startsWith("Q3Dimension MSM7500 ");
            notifyAll();
            this.f318839b = true;
        }
    }

    public synchronized void b(m mVar) {
        mVar.getId();
        mVar.f318822e = true;
        if (this.f318841d == mVar) {
            this.f318841d = null;
        }
        notifyAll();
    }
}
