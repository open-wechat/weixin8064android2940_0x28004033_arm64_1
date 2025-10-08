package i9;

import android.util.SparseArray;
import j9.d0;
import j9.t;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes8.dex */
public class o {

    /* renamed from: a */
    public final HashMap f268449a;

    /* renamed from: b */
    public final SparseArray f268450b;

    /* renamed from: c */
    public final j9.c f268451c;

    /* renamed from: d */
    public final Cipher f268452d;

    /* renamed from: e */
    public final SecretKeySpec f268453e;

    /* renamed from: f */
    public final boolean f268454f;

    /* renamed from: g */
    public boolean f268455g;

    /* renamed from: h */
    public t f268456h;

    public o(File file, byte[] bArr, boolean z16) throws NoSuchPaddingException, NoSuchAlgorithmException {
        Cipher cipher;
        this.f268454f = z16;
        if (bArr != null) {
            j9.a.a(bArr.length == 16);
            try {
                if (d0.f278579a == 18) {
                    try {
                        cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
                    } catch (Throwable unused) {
                    }
                    this.f268452d = cipher;
                    this.f268453e = new SecretKeySpec(bArr, "AES");
                } else {
                    cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                    this.f268452d = cipher;
                    this.f268453e = new SecretKeySpec(bArr, "AES");
                }
            } catch (NoSuchAlgorithmException | NoSuchPaddingException e16) {
                throw new IllegalStateException(e16);
            }
        } else {
            this.f268452d = null;
            this.f268453e = null;
        }
        this.f268449a = new HashMap();
        this.f268450b = new SparseArray();
        this.f268451c = new j9.c(new File(file, "cached_content_index.exi"));
    }

    public final n a(String str, long j16) {
        SparseArray sparseArray = this.f268450b;
        int size = sparseArray.size();
        int i16 = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i16 < size && i16 == sparseArray.keyAt(i16)) {
                i16++;
            }
            iKeyAt = i16;
        }
        n nVar = new n(iKeyAt, str, j16);
        this.f268449a.put(str, nVar);
        sparseArray.put(iKeyAt, str);
        this.f268455g = true;
        return nVar;
    }

    public n b(String str) {
        return (n) this.f268449a.get(str);
    }

    public void c() {
        LinkedList linkedList = new LinkedList();
        HashMap map = this.f268449a;
        for (n nVar : map.values()) {
            if (nVar.f268447c.isEmpty()) {
                linkedList.add(nVar.f268446b);
            }
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            n nVar2 = (n) map.remove((String) it.next());
            if (nVar2 != null) {
                j9.a.d(nVar2.f268447c.isEmpty());
                this.f268450b.remove(nVar2.f268445a);
                this.f268455g = true;
            }
        }
    }

    public void d() throws Throwable {
        DataOutputStream dataOutputStream;
        if (!this.f268455g) {
            return;
        }
        j9.c cVar = this.f268451c;
        DataOutputStream dataOutputStream2 = null;
        try {
            try {
                OutputStream outputStreamB = cVar.b();
                t tVar = this.f268456h;
                if (tVar == null) {
                    this.f268456h = new t(outputStreamB);
                } else {
                    tVar.a(outputStreamB);
                }
                dataOutputStream = new DataOutputStream(this.f268456h);
                try {
                    dataOutputStream.writeInt(1);
                    boolean z16 = this.f268454f;
                    Cipher cipher = this.f268452d;
                    int i16 = (!z16 || cipher == null) ? 0 : 1;
                    dataOutputStream.writeInt(i16);
                    if (i16 != 0) {
                        byte[] bArr = new byte[16];
                        new Random().nextBytes(bArr);
                        dataOutputStream.write(bArr);
                        try {
                            cipher.init(1, this.f268453e, new IvParameterSpec(bArr));
                            dataOutputStream.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(this.f268456h, cipher));
                        } catch (InvalidAlgorithmParameterException e16) {
                            e = e16;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e17) {
                            e = e17;
                            throw new IllegalStateException(e);
                        }
                    } else {
                        dataOutputStream2 = dataOutputStream;
                    }
                    HashMap map = this.f268449a;
                    dataOutputStream2.writeInt(map.size());
                    int i17 = 0;
                    for (n nVar : map.values()) {
                        int i18 = nVar.f268445a;
                        String str = nVar.f268446b;
                        dataOutputStream2.writeInt(i18);
                        dataOutputStream2.writeUTF(str);
                        dataOutputStream2.writeLong(nVar.f268448d);
                        int iHashCode = ((nVar.f268445a * 31) + str.hashCode()) * 31;
                        long j16 = nVar.f268448d;
                        i17 += iHashCode + ((int) (j16 ^ (j16 >>> 32)));
                    }
                    dataOutputStream2.writeInt(i17);
                    dataOutputStream2.close();
                    cVar.f278576b.delete();
                    int i19 = d0.f278579a;
                    this.f268455g = false;
                } catch (IOException e18) {
                    e = e18;
                    dataOutputStream2 = dataOutputStream;
                    throw new a(e);
                } catch (Throwable th6) {
                    th = th6;
                    d0.e(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                dataOutputStream = dataOutputStream2;
            }
        } catch (IOException e19) {
            e = e19;
        }
    }
}
