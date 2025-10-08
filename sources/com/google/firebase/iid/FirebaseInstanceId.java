package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.iid.FirebaseInstanceId;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import na.b;
import org.json.JSONException;
import org.json.JSONObject;
import sa.c0;
import sa.f;
import sa.f0;
import sa.g0;
import sa.h0;
import sa.i;
import sa.i0;
import sa.l;
import sa.p;
import sa.q;
import sa.r;
import t0.n;
import ua.a;

/* loaded from: classes11.dex */
public class FirebaseInstanceId {

    /* renamed from: g */
    public static final long f26281g = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: h */
    public static p f26282h;

    /* renamed from: i */
    public static ScheduledThreadPoolExecutor f26283i;

    /* renamed from: a */
    public final b f26284a;

    /* renamed from: b */
    public final f f26285b;

    /* renamed from: c */
    public final f0 f26286c;

    /* renamed from: d */
    public final i f26287d;

    /* renamed from: e */
    public boolean f26288e;

    /* renamed from: f */
    public boolean f26289f;

    public FirebaseInstanceId(b bVar) {
        boolean z16;
        PackageManager packageManager;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        boolean z17;
        bVar.d();
        f fVar = new f(bVar.f309474a);
        this.f26287d = new i();
        boolean z18 = false;
        this.f26288e = false;
        if (f.a(bVar) == null) {
            throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
        }
        synchronized (FirebaseInstanceId.class) {
            if (f26282h == null) {
                bVar.d();
                f26282h = new p(bVar.f309474a);
            }
        }
        this.f26284a = bVar;
        this.f26285b = fVar;
        this.f26286c = new c0(bVar, this, fVar);
        bVar.d();
        Context context = bVar.f309474a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            z16 = sharedPreferences.getBoolean("auto_init", true);
        } else {
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                try {
                    a aVar = a.f371620b;
                } catch (ClassNotFoundException unused2) {
                    bVar.d();
                    Intent intent = new Intent("com.google.firebase.MESSAGING_EVENT");
                    Context context2 = bVar.f309474a;
                    intent.setPackage(context2.getPackageName());
                    ResolveInfo resolveInfoResolveService = context2.getPackageManager().resolveService(intent, 0);
                    if (resolveInfoResolveService != null && resolveInfoResolveService.serviceInfo != null) {
                    }
                }
                z18 = true;
                z16 = z18;
            } else {
                z16 = applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled");
            }
        }
        this.f26289f = z16;
        synchronized (this) {
            z17 = this.f26289f;
        }
        if (z17) {
            i();
        }
    }

    public static FirebaseInstanceId b() {
        return getInstance(b.a());
    }

    public static synchronized FirebaseInstanceId getInstance(b bVar) {
        return (FirebaseInstanceId) bVar.get(FirebaseInstanceId.class);
    }

    public static String j() {
        h0 h0VarF;
        p pVar = f26282h;
        synchronized (pVar) {
            h0VarF = (h0) ((n) pVar.f354181d).getOrDefault("", null);
            if (h0VarF == null) {
                try {
                    g0 g0Var = pVar.f354180c;
                    Context context = pVar.f354179b;
                    h0 h0VarG = g0Var.g(context, "");
                    h0VarF = h0VarG != null ? h0VarG : g0Var.f(context, "");
                } catch (i0 unused) {
                    b().n();
                    h0VarF = pVar.f354180c.f(pVar.f354179b, "");
                }
                ((n) pVar.f354181d).put("", h0VarF);
            }
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1).digest(h0VarF.f354142a.getPublic().getEncoded());
            bArrDigest[0] = (byte) ((bArrDigest[0] & 15) + 112);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused2) {
            return null;
        }
    }

    public static boolean m() {
        return Log.isLoggable("FirebaseInstanceId", 3);
    }

    public void a() throws IOException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        }
        Bundle bundle = new Bundle();
        bundle.putString("iid-operation", "delete");
        bundle.putString("delete", "1");
        e("*", "*", bundle);
        n();
    }

    public String c() {
        q qVarK = k();
        if (qVarK == null || qVarK.b(this.f26285b.e())) {
            d();
        }
        if (qVarK != null) {
            return qVarK.f354186a;
        }
        return null;
    }

    public final synchronized void d() {
        if (!this.f26288e) {
            f(0L);
        }
    }

    public final String e(String str, String str2, Bundle bundle) {
        c0 c0Var = (c0) this.f26286c;
        c0Var.b(str, str2, bundle);
        return c0Var.a(c0Var.f354128d.b(bundle));
    }

    public final synchronized void f(long j16) {
        r rVar = new r(this, this.f26285b, Math.min(Math.max(30L, j16 << 1), f26281g));
        synchronized (FirebaseInstanceId.class) {
            if (f26283i == null) {
                f26283i = new ScheduledThreadPoolExecutor(1);
            }
            f26283i.schedule(rVar, j16, TimeUnit.SECONDS);
        }
        this.f26288e = true;
    }

    public final void g(String str) throws IOException {
        q qVarK = k();
        if (qVarK == null || qVarK.b(this.f26285b.e())) {
            throw new IOException("token not available");
        }
        Bundle bundle = new Bundle();
        String strValueOf = String.valueOf(str);
        bundle.putString("gcm.topic", strValueOf.length() != 0 ? "/topics/".concat(strValueOf) : new String("/topics/"));
        String strValueOf2 = String.valueOf(str);
        e(qVarK.f354186a, strValueOf2.length() != 0 ? "/topics/".concat(strValueOf2) : new String("/topics/"), bundle);
    }

    public final void h(String str) throws IOException {
        q qVarK = k();
        if (qVarK == null || qVarK.b(this.f26285b.e())) {
            throw new IOException("token not available");
        }
        Bundle bundle = new Bundle();
        String strValueOf = String.valueOf(str);
        bundle.putString("gcm.topic", strValueOf.length() != 0 ? "/topics/".concat(strValueOf) : new String("/topics/"));
        bundle.putString("delete", "1");
        String strValueOf2 = String.valueOf(str);
        e(qVarK.f354186a, strValueOf2.length() != 0 ? "/topics/".concat(strValueOf2) : new String("/topics/"), bundle);
    }

    public final void i() {
        q qVarK = k();
        if (qVarK == null || qVarK.b(this.f26285b.e()) || f26282h.b() != null) {
            d();
        }
    }

    public final q k() {
        q qVarA;
        p pVar = f26282h;
        String strA = f.a(this.f26284a);
        synchronized (pVar) {
            qVarA = q.a(pVar.f354178a.getString(p.a("", strA, "*"), null));
        }
        return qVarA;
    }

    public final String l() throws IOException {
        q qVarA;
        l lVar;
        final String strA = f.a(this.f26284a);
        final String str = "*";
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        }
        p pVar = f26282h;
        synchronized (pVar) {
            qVarA = q.a(pVar.f354178a.getString(p.a("", strA, "*"), null));
        }
        if (qVarA != null && !qVarA.b(this.f26285b.e())) {
            return qVarA.f354186a;
        }
        final i iVar = this.f26287d;
        final l lVar2 = new l(this, strA, str) { // from class: sa.b0

            /* renamed from: a, reason: collision with root package name */
            public final FirebaseInstanceId f354118a;

            /* renamed from: b, reason: collision with root package name */
            public final String f354119b;

            /* renamed from: c, reason: collision with root package name */
            public final String f354120c;

            {
                this.f354118a = this;
                this.f354119b = strA;
                this.f354120c = str;
            }

            @Override // sa.l
            public final String a() throws IOException {
                String string;
                FirebaseInstanceId firebaseInstanceId = this.f354118a;
                String str2 = this.f354119b;
                String str3 = this.f354120c;
                final c0 c0Var = (c0) firebaseInstanceId.f26286c;
                c0Var.getClass();
                final Bundle bundle = new Bundle();
                c0Var.b(str2, str3, bundle);
                final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = c0Var.f354129e;
                scheduledThreadPoolExecutor.execute(new Runnable(c0Var, bundle, taskCompletionSource) { // from class: sa.d0

                    /* renamed from: d, reason: collision with root package name */
                    public final c0 f354131d;

                    /* renamed from: e, reason: collision with root package name */
                    public final Bundle f354132e;

                    /* renamed from: f, reason: collision with root package name */
                    public final TaskCompletionSource f354133f;

                    {
                        this.f354131d = c0Var;
                        this.f354132e = bundle;
                        this.f354133f = taskCompletionSource;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Bundle bundle2 = this.f354132e;
                        TaskCompletionSource taskCompletionSource2 = this.f354133f;
                        c0 c0Var2 = this.f354131d;
                        c0Var2.getClass();
                        try {
                            taskCompletionSource2.setResult(c0Var2.f354128d.b(bundle2));
                        } catch (IOException e16) {
                            taskCompletionSource2.setException(e16);
                        }
                    }
                });
                try {
                    String str4 = (String) Tasks.await(taskCompletionSource.getTask().continueWith(scheduledThreadPoolExecutor, new e0(c0Var)));
                    p pVar2 = FirebaseInstanceId.f26282h;
                    String strE = firebaseInstanceId.f26285b.e();
                    synchronized (pVar2) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        int i16 = q.f354185e;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("token", str4);
                            jSONObject.put("appVersion", strE);
                            jSONObject.put(AppMeasurement.Param.TIMESTAMP, jCurrentTimeMillis);
                            string = jSONObject.toString();
                        } catch (JSONException e16) {
                            new StringBuilder(String.valueOf(e16).length() + 24);
                            string = null;
                        }
                        if (string != null) {
                            SharedPreferences.Editor editorEdit = pVar2.f354178a.edit();
                            editorEdit.putString(p.a("", str2, str3), string);
                            editorEdit.commit();
                        }
                    }
                    return str4;
                } catch (InterruptedException unused) {
                    throw new IOException("SERVICE_NOT_AVAILABLE");
                } catch (ExecutionException e17) {
                    Throwable cause = e17.getCause();
                    if (cause instanceof IOException) {
                        throw ((IOException) cause);
                    }
                    if (cause instanceof RuntimeException) {
                        throw new IOException(cause);
                    }
                    throw new IOException(e17);
                }
            }
        };
        synchronized (iVar) {
            final Pair pair = new Pair(strA, "*");
            final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) ((n) iVar.f354144a).getOrDefault(pair, null);
            if (taskCompletionSource != null) {
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    new StringBuilder(String.valueOf(pair).length() + 29);
                }
                lVar = new l(taskCompletionSource) { // from class: sa.j

                    /* renamed from: a, reason: collision with root package name */
                    public final TaskCompletionSource f354145a;

                    {
                        this.f354145a = taskCompletionSource;
                    }

                    @Override // sa.l
                    public final String a() throws IOException {
                        try {
                            return (String) Tasks.await(this.f354145a.getTask());
                        } catch (InterruptedException e16) {
                            throw new IOException(e16);
                        } catch (ExecutionException e17) {
                            Throwable cause = e17.getCause();
                            if (cause instanceof IOException) {
                                throw ((IOException) cause);
                            }
                            if (cause instanceof RuntimeException) {
                                throw ((RuntimeException) cause);
                            }
                            throw new IOException(cause);
                        }
                    }
                };
            } else {
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    new StringBuilder(String.valueOf(pair).length() + 24);
                }
                final TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                ((n) iVar.f354144a).put(pair, taskCompletionSource2);
                lVar = new l(iVar, lVar2, taskCompletionSource2, pair) { // from class: sa.k

                    /* renamed from: a, reason: collision with root package name */
                    public final i f354151a;

                    /* renamed from: b, reason: collision with root package name */
                    public final l f354152b;

                    /* renamed from: c, reason: collision with root package name */
                    public final TaskCompletionSource f354153c;

                    /* renamed from: d, reason: collision with root package name */
                    public final Pair f354154d;

                    {
                        this.f354151a = iVar;
                        this.f354152b = lVar2;
                        this.f354153c = taskCompletionSource2;
                        this.f354154d = pair;
                    }

                    @Override // sa.l
                    public final String a() {
                        i iVar2 = this.f354151a;
                        l lVar3 = this.f354152b;
                        TaskCompletionSource taskCompletionSource3 = this.f354153c;
                        Pair pair2 = this.f354154d;
                        iVar2.getClass();
                        try {
                            try {
                                String strA2 = lVar3.a();
                                taskCompletionSource3.setResult(strA2);
                                synchronized (iVar2) {
                                    ((t0.n) iVar2.f354144a).remove(pair2);
                                }
                                return strA2;
                            } catch (IOException | RuntimeException e16) {
                                taskCompletionSource3.setException(e16);
                                throw e16;
                            }
                        } catch (Throwable th6) {
                            synchronized (iVar2) {
                                ((t0.n) iVar2.f354144a).remove(pair2);
                                throw th6;
                            }
                        }
                    }
                };
            }
        }
        return lVar.a();
    }

    public final synchronized void n() {
        f26282h.c();
        synchronized (this) {
        }
        if (this.f26289f) {
            d();
        }
    }
}
