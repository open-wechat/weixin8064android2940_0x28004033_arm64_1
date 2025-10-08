package com.google.android.gms.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.tencent.mapsdk.internal.rv;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Properties;
import u3.e;
import u3.j;

/* loaded from: classes11.dex */
final class zzn {
    private static zzo zzd(SharedPreferences sharedPreferences, String str) {
        String string = sharedPreferences.getString(zzak.zzh(str, "|P|"), null);
        String string2 = sharedPreferences.getString(zzak.zzh(str, "|K|"), null);
        if (string == null || string2 == null) {
            return null;
        }
        return new zzo(zzg(string, string2), zze(sharedPreferences, str));
    }

    private static long zze(SharedPreferences sharedPreferences, String str) {
        String string = sharedPreferences.getString(zzak.zzh(str, "cre"), null);
        if (string == null) {
            return 0L;
        }
        try {
            return Long.parseLong(string);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    private static KeyPair zzg(String str, String str2) throws NoSuchAlgorithmException, zzp {
        try {
            byte[] bArrDecode = Base64.decode(str, 8);
            byte[] bArrDecode2 = Base64.decode(str2, 8);
            try {
                KeyFactory keyFactory = KeyFactory.getInstance("RSA");
                return new KeyPair(keyFactory.generatePublic(new X509EncodedKeySpec(bArrDecode)), keyFactory.generatePrivate(new PKCS8EncodedKeySpec(bArrDecode2)));
            } catch (NoSuchAlgorithmException | InvalidKeySpecException e16) {
                new StringBuilder(String.valueOf(e16).length() + 19);
                throw new zzp(e16);
            }
        } catch (IllegalArgumentException e17) {
            throw new zzp(e17);
        }
    }

    private final zzo zzh(Context context, String str) throws zzp, IOException {
        zzo zzoVarZzi;
        try {
            zzoVarZzi = zzi(context, str);
        } catch (zzp e16) {
            e = e16;
        }
        if (zzoVarZzi != null) {
            zze(context, str, zzoVarZzi);
            return zzoVarZzi;
        }
        e = null;
        try {
            zzo zzoVarZzd = zzd(context.getSharedPreferences("com.google.android.gms.appid", 0), str);
            if (zzoVarZzd != null) {
                zzd(context, str, zzoVarZzd);
                return zzoVarZzd;
            }
        } catch (zzp e17) {
            e = e17;
        }
        if (e == null) {
            return null;
        }
        throw e;
    }

    private final zzo zzi(Context context, String str) throws zzp {
        File fileZzj = zzj(context, str);
        if (!fileZzj.exists()) {
            return null;
        }
        try {
            return zzd(fileZzj);
        } catch (IOException e16) {
            if (Log.isLoggable("InstanceID", 3)) {
                new StringBuilder(String.valueOf(e16).length() + 40);
            }
            try {
                return zzd(fileZzj);
            } catch (IOException e17) {
                new StringBuilder(String.valueOf(e17).length() + 45);
                throw new zzp(e17);
            }
        }
    }

    private static File zzj(Context context, String str) {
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
        return new File(zzj(context), string);
    }

    public final zzo zzf(Context context, String str) throws IOException {
        zzo zzoVar = new zzo(zzd.zzk(), System.currentTimeMillis());
        try {
            zzo zzoVarZzh = zzh(context, str);
            if (zzoVarZzh != null) {
                Log.isLoggable("InstanceID", 3);
                return zzoVarZzh;
            }
        } catch (zzp unused) {
        }
        Log.isLoggable("InstanceID", 3);
        zzd(context, str, zzoVar);
        zze(context, str, zzoVar);
        return zzoVar;
    }

    private static zzo zzd(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            Properties properties = new Properties();
            properties.load(fileInputStream);
            String property = properties.getProperty("pub");
            String property2 = properties.getProperty("pri");
            if (property != null && property2 != null) {
                try {
                    zzo zzoVar = new zzo(zzg(property, property2), Long.parseLong(properties.getProperty("cre")));
                    zzd((Throwable) null, fileInputStream);
                    return zzoVar;
                } catch (NumberFormatException e16) {
                    throw new zzp(e16);
                }
            }
            zzd((Throwable) null, fileInputStream);
            return null;
        } finally {
        }
    }

    public static void zzg(Context context, String str) {
        File fileZzj = zzj(context, str);
        if (fileZzj.exists()) {
            fileZzj.delete();
        }
    }

    public static void zzi(Context context) {
        for (File file : zzj(context).listFiles()) {
            if (file.getName().startsWith("com.google.InstanceId")) {
                file.delete();
            }
        }
    }

    private static File zzj(Context context) {
        Object obj = j.f369215a;
        File fileC = e.c(context);
        return (fileC == null || !fileC.isDirectory()) ? context.getFilesDir() : fileC;
    }

    public final zzo zze(Context context, String str) throws zzp, IOException {
        zzo zzoVarZzh = zzh(context, str);
        return zzoVarZzh != null ? zzoVarZzh : zzf(context, str);
    }

    private static void zzd(Context context, String str, zzo zzoVar) throws IOException {
        try {
            Log.isLoggable("InstanceID", 3);
            File fileZzj = zzj(context, str);
            fileZzj.createNewFile();
            Properties properties = new Properties();
            properties.setProperty("pub", zzoVar.zzo());
            properties.setProperty("pri", zzoVar.zzp());
            properties.setProperty("cre", String.valueOf(zzoVar.zzbx));
            FileOutputStream fileOutputStream = new FileOutputStream(fileZzj);
            try {
                properties.store(fileOutputStream, (String) null);
                zzd((Throwable) null, fileOutputStream);
            } finally {
            }
        } catch (IOException e16) {
            new StringBuilder(String.valueOf(e16).length() + 21);
        }
    }

    private final void zze(Context context, String str, zzo zzoVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        try {
            if (zzoVar.equals(zzd(sharedPreferences, str))) {
                return;
            }
        } catch (zzp unused) {
        }
        Log.isLoggable("InstanceID", 3);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(zzak.zzh(str, "|P|"), zzoVar.zzo());
        editorEdit.putString(zzak.zzh(str, "|K|"), zzoVar.zzp());
        editorEdit.putString(zzak.zzh(str, "cre"), String.valueOf(zzoVar.zzbx));
        editorEdit.commit();
    }

    private static /* synthetic */ void zzd(Throwable th6, FileInputStream fileInputStream) throws IOException {
        if (th6 == null) {
            fileInputStream.close();
            return;
        }
        try {
            fileInputStream.close();
        } catch (Throwable th7) {
            com.google.android.gms.internal.gcm.zzf.zzd(th6, th7);
        }
    }

    private static /* synthetic */ void zzd(Throwable th6, FileOutputStream fileOutputStream) throws IOException {
        if (th6 == null) {
            fileOutputStream.close();
            return;
        }
        try {
            fileOutputStream.close();
        } catch (Throwable th7) {
            com.google.android.gms.internal.gcm.zzf.zzd(th6, th7);
        }
    }
}
