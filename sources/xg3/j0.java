package xg3;

import android.os.AsyncTask;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.HttpURLConnection;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: classes6.dex */
public class j0 extends AsyncTask implements ug3.m {

    /* renamed from: d */
    public ug3.q f423467d;

    /* renamed from: e */
    public ug3.l f423468e;

    /* renamed from: f */
    public final /* synthetic */ k0 f423469f;

    public j0(k0 k0Var, h0 h0Var) {
        this.f423469f = k0Var;
    }

    public void a() {
        publishProgress(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ce  */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object doInBackground(java.lang.Object[] r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xg3.j0.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        rg0.j1.i();
        rg0.j1.e().j(new i0(this));
        super.onCancelled();
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) throws BadPaddingException, IllegalAccessException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, IllegalArgumentException, InvalidAlgorithmParameterException {
        byte[] bArrDoFinal;
        Map map;
        ug3.l lVar = (ug3.l) obj;
        if (lVar == null) {
            return;
        }
        ug3.n nVar = lVar.f372897d;
        boolean zK0 = x8.K0((String) nVar.f372903c.get("xm_skey"));
        k0 k0Var = this.f423469f;
        ug3.j jVar = lVar.f372900g;
        if (zK0) {
            jVar.b(-5, "");
        } else {
            ug3.o oVar = lVar.f372898e;
            int i16 = oVar.f372904a;
            if (i16 == 304) {
                k0.a(k0Var, lVar);
            } else if (i16 == 200) {
                Map map2 = k0Var.f423473a;
                if (map2 != null && (map = oVar.f372905b) != null) {
                    for (String str : map.keySet()) {
                        ((HashMap) map2).put(str, (String) map.get(str));
                    }
                }
                if (k0.a(k0Var, lVar) == 0 && lVar.f372896c.f372892b) {
                    s sVar = k0Var.f423476d;
                    byte[] bytes = lVar.f372898e.f372906c.getBytes();
                    sVar.getClass();
                    String str2 = lVar.f372895b;
                    if (str2 == null || str2.length() == 0 || bytes == null || bytes.length == 0) {
                        m2.e("Msg.Plugin.HttpRequestCache", "setCache, invalid argument", null);
                    } else {
                        sVar.a();
                        String strB = sVar.b(str2, nVar.f372902b);
                        try {
                            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(rj.k.g(strB.toString().getBytes()).substring(8, 16).getBytes()));
                            Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            cipher.init(1, secretKeyGenerateSecret, new IvParameterSpec("12345678".getBytes()));
                            bArrDoFinal = cipher.doFinal(bytes);
                        } catch (Exception e16) {
                            m2.n("Msg.Plugin.HttpRequestCache", e16, "", new Object[0]);
                            bArrDoFinal = null;
                        }
                        if (bArrDoFinal == null) {
                            m2.e("Msg.Plugin.HttpRequestCache", "encrypt fail, cipherText is null", null);
                        } else {
                            w6.T(sVar.f423514a + strB, bArrDoFinal, 0, bArrDoFinal.length);
                            boolean z16 = x8.f182599a;
                        }
                    }
                }
            } else {
                String str3 = k0.f423471g;
                k0Var.getClass();
                if (k0.f423472h == null) {
                    k0.f423472h = new SparseArray();
                    for (Field field : HttpURLConnection.class.getDeclaredFields()) {
                        int modifiers = field.getModifiers();
                        String name = field.getName();
                        if (name != null && name.startsWith("HTTP_") && Modifier.isPublic(modifiers) && Modifier.isFinal(modifiers) && Modifier.isStatic(modifiers)) {
                            try {
                                int i17 = field.getInt(0);
                                StringBuilder sb6 = new StringBuilder();
                                String[] strArrSplit = name.split("_");
                                if (strArrSplit != null) {
                                    for (int i18 = 1; i18 < strArrSplit.length; i18++) {
                                        sb6.append(strArrSplit[i18]);
                                        sb6.append(' ');
                                    }
                                    sb6.append("error");
                                }
                                k0.f423472h.put(i17, sb6.toString().toLowerCase());
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                String strE = (String) k0.f423472h.get(i16);
                if (strE == null) {
                    strE = k0Var.e(i16, "request error");
                }
                jVar.b(i16, strE);
            }
        }
        jVar.a();
        Map map3 = k0Var.f423477e;
        long j16 = lVar.f372894a;
        ((HashMap) map3).remove(Long.valueOf(j16));
        ((HashMap) k0Var.f423478f).remove(Long.valueOf(j16));
    }

    @Override // android.os.AsyncTask
    public void onProgressUpdate(Object[] objArr) {
        ug3.j jVar = this.f423468e.f372900g;
        ((Integer[]) objArr)[0].intValue();
        jVar.getClass();
    }
}
