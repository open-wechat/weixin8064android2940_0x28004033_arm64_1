package com.tencent.mm.plugin.appbrand;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Printer;

/* loaded from: classes8.dex */
public final class xe implements xd5.a {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f86886a = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    public final Handler f86887b;

    public xe() {
        this.f86887b = Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(Looper.getMainLooper()) : null;
    }

    @Override // xd5.a
    public void dispatchMessage(Message message) {
        this.f86886a.dispatchMessage(message);
    }

    @Override // xd5.a
    public void dump(Printer printer, String str) {
        this.f86886a.dump(printer, str);
    }

    @Override // xd5.a
    public boolean executeOrSendMessage(Message message) {
        return this.f86886a.executeOrSendMessage(message);
    }

    @Override // xd5.a
    public Looper getLooper() {
        return this.f86886a.getLooper();
    }

    @Override // xd5.a
    public String getMessageName(Message message) {
        return this.f86886a.getMessageName(message);
    }

    @Override // xd5.a
    public Handler getSelf() {
        return this.f86886a.getSelf();
    }

    @Override // xd5.a
    public ee5.b getSerial() {
        return this.f86886a.getSerial();
    }

    @Override // xd5.a
    public String getSerialTag() {
        return this.f86886a.getSerialTag();
    }

    @Override // xd5.a
    public boolean hasMessages(int i16) {
        return this.f86886a.hasMessages(i16);
    }

    @Override // xd5.a
    public boolean isQuit() {
        return this.f86886a.isQuit();
    }

    @Override // xd5.a
    public Message obtainMessage() {
        return this.f86886a.obtainMessage();
    }

    @Override // xd5.a
    public boolean post(Runnable runnable) {
        return this.f86886a.post(runnable);
    }

    @Override // xd5.a
    public boolean postAtFrontOfQueue(Runnable runnable) {
        return this.f86886a.postAtFrontOfQueue(runnable);
    }

    @Override // xd5.a
    public boolean postAtTime(Runnable runnable, long j16) {
        return this.f86886a.postAtTime(runnable, j16);
    }

    @Override // xd5.a
    public boolean postDelayed(Runnable runnable, long j16) {
        return this.f86886a.postDelayed(runnable, j16);
    }

    @Override // xd5.a
    public boolean quit() {
        return this.f86886a.quit();
    }

    @Override // xd5.a
    public void removeCallbacks(Runnable runnable, Object obj) {
        this.f86886a.removeCallbacks(runnable, obj);
    }

    @Override // xd5.a
    public void removeCallbacksAndMessages(Object obj) {
        this.f86886a.removeCallbacksAndMessages(obj);
        Handler handler = this.f86887b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(obj);
        }
    }

    @Override // xd5.a
    public void removeMessages(int i16) {
        this.f86886a.removeMessages(i16);
    }

    @Override // xd5.a
    public boolean sendEmptyMessage(int i16) {
        return this.f86886a.sendEmptyMessage(i16);
    }

    @Override // xd5.a
    public boolean sendEmptyMessageAtTime(int i16, long j16) {
        return this.f86886a.sendEmptyMessageAtTime(i16, j16);
    }

    @Override // xd5.a
    public boolean sendEmptyMessageDelayed(int i16, long j16) {
        return this.f86886a.sendEmptyMessageDelayed(i16, j16);
    }

    @Override // xd5.a
    public boolean sendMessage(Message message) {
        return this.f86886a.sendMessage(message);
    }

    @Override // xd5.a
    public boolean sendMessageAtFrontOfQueue(Message message) {
        return this.f86886a.sendMessageAtFrontOfQueue(message);
    }

    @Override // xd5.a
    public boolean sendMessageAtTime(Message message, long j16) {
        return this.f86886a.sendMessageAtTime(message, j16);
    }

    @Override // xd5.a
    public boolean sendMessageDelayed(Message message, long j16) {
        return this.f86886a.sendMessageDelayed(message, j16);
    }

    @Override // xd5.a
    public boolean hasMessages(int i16, Object obj) {
        return this.f86886a.hasMessages(i16, obj);
    }

    @Override // xd5.a
    public Message obtainMessage(int i16) {
        return this.f86886a.obtainMessage(i16);
    }

    @Override // xd5.a
    public boolean postAtTime(Runnable runnable, Object obj, long j16) {
        return this.f86886a.postAtTime(runnable, obj, j16);
    }

    @Override // xd5.a
    public boolean postDelayed(Runnable runnable, Object obj, long j16) {
        return this.f86886a.postDelayed(runnable, obj, j16);
    }

    @Override // xd5.a
    public void removeCallbacks(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        this.f86886a.removeCallbacks(runnable);
        Handler handler = this.f86887b;
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
    }

    @Override // xd5.a
    public void removeMessages(int i16, Object obj) {
        this.f86886a.removeMessages(i16, obj);
    }

    @Override // xd5.a
    public Message obtainMessage(int i16, int i17, int i18) {
        return this.f86886a.obtainMessage(i16, i17, i18);
    }

    @Override // xd5.a
    public Message obtainMessage(int i16, int i17, int i18, Object obj) {
        return this.f86886a.obtainMessage(i16, i17, i18, obj);
    }

    @Override // xd5.a
    public Message obtainMessage(int i16, Object obj) {
        return this.f86886a.obtainMessage(i16, obj);
    }
}
