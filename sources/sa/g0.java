package sa;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.internal.firebase_messaging.zzh;
import com.tencent.mapsdk.internal.rv;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Properties;

/* loaded from: classes11.dex */
public final class g0 {
    public static h0 a(SharedPreferences sharedPreferences, String str) throws i0, NoSuchAlgorithmException, NumberFormatException {
        long j16;
        String string = sharedPreferences.getString(p.d(str, "|P|"), null);
        String string2 = sharedPreferences.getString(p.d(str, "|K|"), null);
        if (string == null || string2 == null) {
            return null;
        }
        KeyPair keyPairE = e(string, string2);
        String string3 = sharedPreferences.getString(p.d(str, "cre"), null);
        if (string3 != null) {
            try {
                j16 = Long.parseLong(string3);
            } catch (NumberFormatException unused) {
            }
        } else {
            j16 = 0;
        }
        return new h0(keyPairE, j16);
    }

    public static h0 b(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            Properties properties = new Properties();
            properties.load(fileInputStream);
            String property = properties.getProperty("pub");
            String property2 = properties.getProperty("pri");
            if (property != null && property2 != null) {
                try {
                    h0 h0Var = new h0(e(property, property2), Long.parseLong(properties.getProperty("cre")));
                    fileInputStream.close();
                    return h0Var;
                } catch (NumberFormatException e16) {
                    throw new i0(e16);
                }
            }
            fileInputStream.close();
            return null;
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                try {
                    fileInputStream.close();
                } catch (Throwable th8) {
                    zzh.zza(th6, th8);
                }
                throw th7;
            }
        }
    }

    public static void c(Context context, String str, h0 h0Var) throws IOException {
        try {
            Log.isLoggable("FirebaseInstanceId", 3);
            File fileI = i(context, str);
            fileI.createNewFile();
            Properties properties = new Properties();
            properties.setProperty("pub", Base64.encodeToString(h0Var.f354142a.getPublic().getEncoded(), 11));
            properties.setProperty("pri", Base64.encodeToString(h0Var.f354142a.getPrivate().getEncoded(), 11));
            properties.setProperty("cre", String.valueOf(h0Var.f354143b));
            FileOutputStream fileOutputStream = new FileOutputStream(fileI);
            try {
                properties.store(fileOutputStream, (String) null);
                fileOutputStream.close();
            } finally {
            }
        } catch (IOException e16) {
            new StringBuilder(String.valueOf(e16).length() + 21);
        }
    }

    public static KeyPair e(String str, String str2) throws i0, NoSuchAlgorithmException {
        try {
            byte[] bArrDecode = Base64.decode(str, 8);
            byte[] bArrDecode2 = Base64.decode(str2, 8);
            try {
                KeyFactory keyFactory = KeyFactory.getInstance("RSA");
                return new KeyPair(keyFactory.generatePublic(new X509EncodedKeySpec(bArrDecode)), keyFactory.generatePrivate(new PKCS8EncodedKeySpec(bArrDecode2)));
            } catch (NoSuchAlgorithmException | InvalidKeySpecException e16) {
                new StringBuilder(String.valueOf(e16).length() + 19);
                throw new i0(e16);
            }
        } catch (IllegalArgumentException e17) {
            throw new i0(e17);
        }
    }

    public static File i(Context context, String str) {
        String string;
        if (TextUtils.isEmpty(str)) {
            string = "com.google.InstanceId.properties";
        } else {
            try {
                String strEncodeToString = Base64.encodeToString(str.getBytes(rv.f32703b), 11);
                StringBuilder sb6 = new StringBuilder(String.valueOf(strEncodeToString).length() + 33);
                sb6.append("com.google.InstanceId_");
                sb6.append(strEncodeToString);
                sb6.append(".properties");
                string = sb6.toString();
            } catch (UnsupportedEncodingException e16) {
                throw new AssertionError(e16);
            }
        }
        Object obj = u3.j.f369215a;
        File fileC = u3.e.c(context);
        if (fileC == null || !fileC.isDirectory()) {
            fileC = context.getFilesDir();
        }
        return new File(fileC, string);
    }

    public final void d(Context context, String str, h0 h0Var) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        try {
            if (h0Var.equals(a(sharedPreferences, str))) {
                return;
            }
        } catch (i0 unused) {
        }
        Log.isLoggable("FirebaseInstanceId", 3);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(p.d(str, "|P|"), Base64.encodeToString(h0Var.f354142a.getPublic().getEncoded(), 11));
        editorEdit.putString(p.d(str, "|K|"), Base64.encodeToString(h0Var.f354142a.getPrivate().getEncoded(), 11));
        editorEdit.putString(p.d(str, "cre"), String.valueOf(h0Var.f354143b));
        editorEdit.commit();
    }

    public final h0 f(Context context, String str) throws NoSuchAlgorithmException, NumberFormatException, IOException {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(2048);
            h0 h0Var = new h0(keyPairGenerator.generateKeyPair(), System.currentTimeMillis());
            try {
                h0 h0VarG = g(context, str);
                if (h0VarG != null) {
                    Log.isLoggable("FirebaseInstanceId", 3);
                    return h0VarG;
                }
            } catch (i0 unused) {
            }
            Log.isLoggable("FirebaseInstanceId", 3);
            c(context, str, h0Var);
            d(context, str, h0Var);
            return h0Var;
        } catch (NoSuchAlgorithmException e16) {
            throw new AssertionError(e16);
        }
    }

    public final h0 g(Context context, String str) throws i0, NoSuchAlgorithmException, NumberFormatException, IOException {
        h0 h0VarH;
        try {
            h0VarH = h(context, str);
        } catch (i0 e16) {
            e = e16;
        }
        if (h0VarH != null) {
            d(context, str, h0VarH);
            return h0VarH;
        }
        e = null;
        try {
            h0 h0VarA = a(context.getSharedPreferences("com.google.android.gms.appid", 0), str);
            if (h0VarA != null) {
                c(context, str, h0VarA);
                return h0VarA;
            }
        } catch (i0 e17) {
            e = e17;
        }
        if (e == null) {
            return null;
        }
        throw e;
    }

    public final h0 h(Context context, String str) throws i0 {
        File fileI = i(context, str);
        if (!fileI.exists()) {
            return null;
        }
        try {
            return b(fileI);
        } catch (IOException e16) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                new StringBuilder(String.valueOf(e16).length() + 40);
            }
            try {
                return b(fileI);
            } catch (IOException e17) {
                new StringBuilder(String.valueOf(e17).length() + 45);
                throw new i0(e17);
            }
        }
    }
}
