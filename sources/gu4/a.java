package gu4;

import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.service.CommonProcessService;
import com.tencent.mm.service.MMService;

/* loaded from: classes11.dex */
public class a extends j {

    /* renamed from: d */
    public final /* synthetic */ CommonProcessService f256149d;

    public a(CommonProcessService commonProcessService) {
        this.f256149d = commonProcessService;
    }

    @Override // gu4.l
    public void fa(final Intent intent) {
        CommonProcessService commonProcessService = this.f256149d;
        if (intent != null) {
            CommonProcessService.a(commonProcessService, Boolean.valueOf(intent.getBooleanExtra("isTreadPool", false)), new Runnable() { // from class: gu4.a$$c
                @Override // java.lang.Runnable
                public final void run() {
                    a aVar = this.f256154d;
                    aVar.getClass();
                    ClassLoader classLoader = CommonProcessService.class.getClassLoader();
                    Intent intent2 = intent;
                    intent2.setExtrasClassLoader(classLoader);
                    String stringExtra = intent2.getStringExtra("class_name");
                    MMService mMService = (MMService) CommonProcessService.f182714g.get(stringExtra);
                    if (mMService != null) {
                        mMService.a(intent2, "unbind");
                        j0.a(54L, 1L, false);
                    }
                    m2.j(aVar.f256149d.c(), "unbindService() class_name = %s", stringExtra);
                }
            });
        } else {
            m2.j(commonProcessService.c(), "unbindService() intent == null", null);
        }
        j0.a(53L, 1L, false);
    }

    @Override // gu4.l
    public void qc(final Intent intent, final h hVar) {
        CommonProcessService commonProcessService = this.f256149d;
        if (intent != null) {
            CommonProcessService.a(commonProcessService, Boolean.valueOf(intent.getBooleanExtra("isTreadPool", false)), new Runnable() { // from class: gu4.a$$d
                @Override // java.lang.Runnable
                public final void run() {
                    CommonProcessService commonProcessService2 = this.f256156d.f256149d;
                    ClassLoader classLoader = CommonProcessService.class.getClassLoader();
                    Intent intent2 = intent;
                    intent2.setExtrasClassLoader(classLoader);
                    String stringExtra = intent2.getStringExtra("class_name");
                    try {
                        IBinder iBinderA = CommonProcessService.b(commonProcessService2, stringExtra).a(intent2, "bind");
                        h hVar2 = hVar;
                        if (hVar2 != null) {
                            try {
                                hVar2.Jb(iBinderA);
                            } catch (RemoteException e16) {
                                m2.j(commonProcessService2.c(), "bindService() immserviceConnectionStubAIDL RemoteException: %s", e16.getMessage());
                            }
                        }
                        j0.a(39L, 1L, false);
                        m2.j(commonProcessService2.c(), "bindService() class_name = %s", stringExtra);
                    } catch (Exception e17) {
                        m2.j(commonProcessService2.c(), "bindService()  Class.forName(%s) Exception: %s", stringExtra, e17.getMessage());
                    }
                }
            });
        } else {
            m2.j(commonProcessService.c(), "bindService() intent == null", null);
        }
        j0.a(38L, 1L, false);
    }

    @Override // gu4.l
    public void startService(final Intent intent) {
        CommonProcessService commonProcessService = this.f256149d;
        if (intent != null) {
            CommonProcessService.a(commonProcessService, Boolean.valueOf(intent.getBooleanExtra("isTreadPool", false)), new Runnable() { // from class: gu4.a$$a
                @Override // java.lang.Runnable
                public final void run() {
                    CommonProcessService commonProcessService2 = this.f256150d.f256149d;
                    ClassLoader classLoader = CommonProcessService.class.getClassLoader();
                    Intent intent2 = intent;
                    intent2.setExtrasClassLoader(classLoader);
                    String stringExtra = intent2.getStringExtra("class_name");
                    try {
                        CommonProcessService.b(commonProcessService2, stringExtra).a(intent2, "start");
                        j0.a(8L, 1L, false);
                        m2.j(commonProcessService2.c(), "startService() class_name = %s", stringExtra);
                    } catch (Exception e16) {
                        m2.j(commonProcessService2.c(), "startService()  Class.forName(%s) Exception: %s", stringExtra, e16.getMessage());
                    }
                }
            });
        } else {
            m2.j(commonProcessService.c(), "startService() intent == null", null);
        }
        j0.a(7L, 1L, false);
    }

    @Override // gu4.l
    public void stopService(final Intent intent) {
        CommonProcessService commonProcessService = this.f256149d;
        if (intent != null) {
            CommonProcessService.a(commonProcessService, Boolean.valueOf(intent.getBooleanExtra("isTreadPool", false)), new Runnable() { // from class: gu4.a$$b
                @Override // java.lang.Runnable
                public final void run() {
                    a aVar = this.f256152d;
                    aVar.getClass();
                    ClassLoader classLoader = CommonProcessService.class.getClassLoader();
                    Intent intent2 = intent;
                    intent2.setExtrasClassLoader(classLoader);
                    String stringExtra = intent2.getStringExtra("class_name");
                    MMService mMService = (MMService) CommonProcessService.f182714g.get(stringExtra);
                    if (mMService != null) {
                        mMService.a(intent2, "stop");
                        j0.a(24L, 1L, false);
                    }
                    m2.j(aVar.f256149d.c(), "stopService() class_name = %s", stringExtra);
                }
            });
        } else {
            m2.j(commonProcessService.c(), "stopService() intent == null", null);
        }
        j0.a(23L, 1L, false);
    }
}
