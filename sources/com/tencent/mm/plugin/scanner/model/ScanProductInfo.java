package com.tencent.mm.plugin.scanner.model;

import gl.d4;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u0000J\u0006\u0010,\u001a\u00020-J\b\u0010.\u001a\u00020-H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R\u001a\u0010!\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001a\u0010$\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017R\u001a\u0010'\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017\u00a8\u0006/"}, d2 = {"Lcom/tencent/mm/plugin/scanner/model/ScanProductInfo;", "", "()V", "age", "", "getAge", "()I", "setAge", "(I)V", "classId", "getClassId", "setClassId", "hit", "getHit", "setHit", d4.COL_ID, "getId", "setId", "prob", "", "getProb", "()F", "setProb", "(F)V", "shouldShow", "", "getShouldShow", "()Z", "setShouldShow", "(Z)V", "x1", "getX1", "setX1", "x2", "getX2", "setX2", "y1", "getY1", "setY1", "y2", "getY2", "setY2", "copy", "toCopy", "toDebugString", "", "toString", "scan-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes13.dex */
public final class ScanProductInfo {
    private int age;
    private int classId;
    private int hit;
    private int id;
    private float prob;
    private boolean shouldShow;
    private float x1;
    private float x2;
    private float y1;
    private float y2;

    public final ScanProductInfo copy(ScanProductInfo toCopy) {
        kotlin.jvm.internal.o.g(toCopy, "toCopy");
        this.x1 = toCopy.x1;
        this.x2 = toCopy.x2;
        this.y1 = toCopy.y1;
        this.y2 = toCopy.y2;
        this.prob = toCopy.prob;
        this.id = toCopy.id;
        this.age = toCopy.age;
        this.hit = toCopy.hit;
        this.classId = toCopy.classId;
        this.shouldShow = toCopy.shouldShow;
        return this;
    }

    public final int getAge() {
        return this.age;
    }

    public final int getClassId() {
        return this.classId;
    }

    public final int getHit() {
        return this.hit;
    }

    public final int getId() {
        return this.id;
    }

    public final float getProb() {
        return this.prob;
    }

    public final boolean getShouldShow() {
        return this.shouldShow;
    }

    public final float getX1() {
        return this.x1;
    }

    public final float getX2() {
        return this.x2;
    }

    public final float getY1() {
        return this.y1;
    }

    public final float getY2() {
        return this.y2;
    }

    public final void setAge(int i16) {
        this.age = i16;
    }

    public final void setClassId(int i16) {
        this.classId = i16;
    }

    public final void setHit(int i16) {
        this.hit = i16;
    }

    public final void setId(int i16) {
        this.id = i16;
    }

    public final void setProb(float f16) {
        this.prob = f16;
    }

    public final void setShouldShow(boolean z16) {
        this.shouldShow = z16;
    }

    public final void setX1(float f16) {
        this.x1 = f16;
    }

    public final void setX2(float f16) {
        this.x2 = f16;
    }

    public final void setY1(float f16) {
        this.y1 = f16;
    }

    public final void setY2(float f16) {
        this.y2 = f16;
    }

    public final String toDebugString() {
        return "shouldShow: " + this.shouldShow + "\nlocation: " + this.x1 + ", " + this.y1 + ", " + this.x2 + ", " + this.y2 + "\nprob: " + this.prob + "\ntrackId: " + this.id + "\nage: " + this.age + "\nhit: " + this.hit + "\nclassId: " + this.classId + '\n';
    }

    public String toString() {
        return "ScanProductInfo: (" + this.x1 + ", " + this.y1 + "), (" + this.x2 + ", " + this.y2 + ") prob=" + this.prob + ", id=" + this.id + ", age=" + this.age + ", hit=" + this.hit + ", classId: " + this.classId + ", shouldShow=" + this.shouldShow;
    }
}
