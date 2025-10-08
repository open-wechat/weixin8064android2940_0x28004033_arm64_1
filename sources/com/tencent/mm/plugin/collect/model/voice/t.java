package com.tencent.mm.plugin.collect.model.voice;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    public final p f90791a = new p();

    public t(r rVar) {
    }

    public void a() throws InterruptedException {
        p pVar = this.f90791a;
        pVar.f90785g = true;
        Thread thread = pVar.f90781c;
        if (thread != null) {
            try {
                thread.join();
            } catch (InterruptedException e16) {
                m2.j("MicroMsg.OfflineVoice.InnerSynthesizer", "stop() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            }
        }
        try {
            ((kz.a) ((lz.h) n0.c(lz.h.class))).aa();
            pVar.f90782d.release();
        } catch (Throwable th6) {
            m2.j("MicroMsg.OfflineVoice.InnerSynthesizer", "destroy() Exception:%s %s", th6.getClass().getSimpleName(), th6.getMessage());
        }
        pVar.f90784f = false;
    }
}
