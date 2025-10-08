package com.tencent.matrix.openglleak.detector;

import android.os.Process;
import com.tencent.matrix.openglleak.hook.OpenGLHook;
import com.tencent.matrix.openglleak.utils.EGLHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import vi.j;

/* loaded from: classes11.dex */
public class d extends b {

    /* renamed from: e */
    public final /* synthetic */ OpenglIndexDetectorService f34333e;

    public d(OpenglIndexDetectorService openglIndexDetectorService) {
        this.f34333e = openglIndexDetectorService;
    }

    @Override // com.tencent.matrix.openglleak.detector.c
    public void kh() {
        this.f34333e.stopSelf();
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iMyPid));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/matrix/openglleak/detector/OpenglIndexDetectorService$1", "destory", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/matrix/openglleak/detector/OpenglIndexDetectorService$1", "destory", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/matrix/openglleak/detector/OpenglIndexDetectorService$1", "destory", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
        System.exit(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(obj2, "com/tencent/matrix/openglleak/detector/OpenglIndexDetectorService$1", "destory", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
    }

    @Override // com.tencent.matrix.openglleak.detector.c
    public Map og() {
        int i16 = OpenglIndexDetectorService.f34329e;
        this.f34333e.getClass();
        EGLHelper.a();
        OpenGLHook.getInstance().init();
        j.c("matrix.OpenglIndexDetectorService", "init env succ", new Object[0]);
        int funcIndex = FuncSeeker.getFuncIndex("glGenTextures");
        j.c("matrix.OpenglIndexDetectorService", "glGenTextures index:" + funcIndex, new Object[0]);
        int funcIndex2 = FuncSeeker.getFuncIndex("glDeleteTextures");
        j.c("matrix.OpenglIndexDetectorService", "glDeleteTextures index:" + funcIndex2, new Object[0]);
        int funcIndex3 = FuncSeeker.getFuncIndex("glGenBuffers");
        j.c("matrix.OpenglIndexDetectorService", "glGenBuffers index:" + funcIndex3, new Object[0]);
        int funcIndex4 = FuncSeeker.getFuncIndex("glDeleteBuffers");
        j.c("matrix.OpenglIndexDetectorService", "glDeleteBuffers index:" + funcIndex4, new Object[0]);
        int funcIndex5 = FuncSeeker.getFuncIndex("glGenFramebuffers");
        j.c("matrix.OpenglIndexDetectorService", "glGenFramebuffers index:" + funcIndex5, new Object[0]);
        int funcIndex6 = FuncSeeker.getFuncIndex("glDeleteFramebuffers");
        j.c("matrix.OpenglIndexDetectorService", "glDeleteFramebuffers index:" + funcIndex6, new Object[0]);
        int funcIndex7 = FuncSeeker.getFuncIndex("glGenRenderbuffers");
        j.c("matrix.OpenglIndexDetectorService", "glGenRenderbuffers index:" + funcIndex7, new Object[0]);
        int funcIndex8 = FuncSeeker.getFuncIndex("glDeleteRenderbuffers");
        j.c("matrix.OpenglIndexDetectorService", "glDeleteRenderbuffers index:" + funcIndex8, new Object[0]);
        int funcIndex9 = FuncSeeker.getFuncIndex("glTexImage2D");
        j.c("matrix.OpenglIndexDetectorService", "glTexImage2DIndex index:" + funcIndex9, new Object[0]);
        int funcIndex10 = FuncSeeker.getFuncIndex("glTexImage3D");
        j.c("matrix.OpenglIndexDetectorService", "glTexImage3DIndex index:" + funcIndex10, new Object[0]);
        int funcIndex11 = FuncSeeker.getFuncIndex("glBindTexture");
        j.c("matrix.OpenglIndexDetectorService", "glBindTextureIndex index:" + funcIndex11, new Object[0]);
        int funcIndex12 = FuncSeeker.getFuncIndex("glBindBuffer");
        j.c("matrix.OpenglIndexDetectorService", "glBindBufferIndex index:" + funcIndex12, new Object[0]);
        int funcIndex13 = FuncSeeker.getFuncIndex("glBindFramebuffer");
        j.c("matrix.OpenglIndexDetectorService", "glBindFramebufferIndex index:" + funcIndex13, new Object[0]);
        int funcIndex14 = FuncSeeker.getFuncIndex("glBindRenderbuffer");
        j.c("matrix.OpenglIndexDetectorService", "glBindRenderbufferIndex index:" + funcIndex14, new Object[0]);
        int funcIndex15 = FuncSeeker.getFuncIndex("glBufferData");
        j.c("matrix.OpenglIndexDetectorService", "glBufferData index:" + funcIndex15, new Object[0]);
        int funcIndex16 = FuncSeeker.getFuncIndex("glRenderbufferStorage");
        j.c("matrix.OpenglIndexDetectorService", "glRenderbufferStorage index:" + funcIndex16, new Object[0]);
        if (funcIndex * funcIndex2 * funcIndex3 * funcIndex4 * funcIndex5 * funcIndex6 * funcIndex7 * funcIndex8 * funcIndex9 * funcIndex10 * funcIndex11 * funcIndex12 * funcIndex13 * funcIndex14 * funcIndex16 * funcIndex15 == 0) {
            j.b("matrix.OpenglIndexDetectorService", "seek func index fail!", new Object[0]);
            return null;
        }
        HashMap map = new HashMap();
        map.put("glGenTextures", Integer.valueOf(funcIndex));
        map.put("glDeleteTextures", Integer.valueOf(funcIndex2));
        map.put("glGenBuffers", Integer.valueOf(funcIndex3));
        map.put("glDeleteBuffers", Integer.valueOf(funcIndex4));
        map.put("glGenFramebuffers", Integer.valueOf(funcIndex5));
        map.put("glDeleteFramebuffers", Integer.valueOf(funcIndex6));
        map.put("glGenRenderbuffers", Integer.valueOf(funcIndex7));
        map.put("glDeleteRenderbuffers", Integer.valueOf(funcIndex8));
        map.put("glTexImage2D", Integer.valueOf(funcIndex9));
        map.put("glTexImage3D", Integer.valueOf(funcIndex10));
        map.put("glBindTexture", Integer.valueOf(funcIndex11));
        map.put("glBindBuffer", Integer.valueOf(funcIndex12));
        map.put("glBindFramebuffer", Integer.valueOf(funcIndex13));
        map.put("glBindRenderbuffer", Integer.valueOf(funcIndex14));
        map.put("glBufferData", Integer.valueOf(funcIndex15));
        map.put("glRenderbufferStorage", Integer.valueOf(funcIndex16));
        j.c("matrix.OpenglIndexDetectorService", "seek func index succ!", new Object[0]);
        return map;
    }
}
