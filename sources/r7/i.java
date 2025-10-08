package r7;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class i extends l implements Iterable {

    /* renamed from: d */
    public final List f342903d = new ArrayList();

    /* renamed from: e */
    public final List f342904e = new ArrayList();

    /* renamed from: f */
    public final transient g f342905f = new g();

    @Override // r7.l
    public i d() {
        return this;
    }

    @Override // r7.l
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (((ArrayList) this.f342903d).equals(iVar.f342903d)) {
            if (((ArrayList) this.f342904e).equals(iVar.f342904e)) {
                return true;
            }
        }
        return false;
    }

    @Override // r7.l
    public void g(m mVar) throws IOException {
        mVar.g();
        Iterator it = ((ArrayList) this.f342903d).iterator();
        Iterator it5 = ((ArrayList) this.f342904e).iterator();
        boolean z16 = true;
        while (it.hasNext()) {
            if (!z16) {
                mVar.h();
            }
            String str = (String) it.next();
            Writer writer = mVar.f342925a;
            writer.write(34);
            mVar.d(str);
            writer.write(34);
            mVar.e();
            ((l) it5.next()).g(mVar);
            z16 = false;
        }
        mVar.f();
    }

    public i h(String str, l lVar) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        if (lVar == null) {
            throw new NullPointerException("value is null");
        }
        ArrayList arrayList = (ArrayList) this.f342903d;
        int size = arrayList.size();
        g gVar = this.f342905f;
        gVar.getClass();
        int iHashCode = str.hashCode();
        byte[] bArr = gVar.f342900a;
        int length = iHashCode & (bArr.length - 1);
        if (size < 255) {
            bArr[length] = (byte) (size + 1);
        } else {
            bArr[length] = 0;
        }
        arrayList.add(str);
        ((ArrayList) this.f342904e).add(lVar);
        return this;
    }

    @Override // r7.l
    public int hashCode() {
        return ((((ArrayList) this.f342903d).hashCode() + 31) * 31) + ((ArrayList) this.f342904e).hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new f(this, ((ArrayList) this.f342903d).iterator(), ((ArrayList) this.f342904e).iterator());
    }

    public l j(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        int iK = k(str);
        if (iK != -1) {
            return (l) ((ArrayList) this.f342904e).get(iK);
        }
        return null;
    }

    public int k(String str) {
        g gVar = this.f342905f;
        gVar.getClass();
        int iHashCode = str.hashCode();
        int i16 = (gVar.f342900a[iHashCode & (r0.length - 1)] & 255) - 1;
        List list = this.f342903d;
        return (i16 == -1 || !str.equals(((ArrayList) list).get(i16))) ? ((ArrayList) list).lastIndexOf(str) : i16;
    }
}
