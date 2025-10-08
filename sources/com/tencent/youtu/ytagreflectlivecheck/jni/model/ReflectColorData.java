package com.tencent.youtu.ytagreflectlivecheck.jni.model;

import java.util.ArrayList;

/* loaded from: classes13.dex */
public class ReflectColorData {
    public long begin_time;
    public long changepoint_time;
    public ArrayList<Long> changepoint_time_list;
    public int config_begin;
    public int frame_num;
    public int height;
    public ArrayList<ColorImgData> images_data;
    public int landmark_num;
    public String log;
    public float offset_sys;
    public String reflect_video;
    public String version;
    public int width;

    public long getBegin_time() {
        return this.begin_time;
    }

    public long getChangepoint_time() {
        return this.changepoint_time;
    }

    public int getConfig_begin() {
        return this.config_begin;
    }

    public int getFrame_num() {
        return this.frame_num;
    }

    public int getHeight() {
        return this.height;
    }

    public ArrayList<ColorImgData> getImages_data() {
        return this.images_data;
    }

    public int getLandmark_num() {
        return this.landmark_num;
    }

    public String getLog() {
        return this.log;
    }

    public float getOffset_sys() {
        return this.offset_sys;
    }

    public String getReflect_video() {
        return this.reflect_video;
    }

    public int getWidth() {
        return this.width;
    }

    public void setBegin_time(long j16) {
        this.begin_time = j16;
    }

    public void setChangepoint_time(long j16) {
        this.changepoint_time = j16;
    }

    public void setConfig_begin(int i16) {
        this.config_begin = i16;
    }

    public void setFrame_num(int i16) {
        this.frame_num = i16;
    }

    public void setHeight(int i16) {
        this.height = i16;
    }

    public void setImages_data(ArrayList<ColorImgData> arrayList) {
        this.images_data = arrayList;
    }

    public void setLandmark_num(int i16) {
        this.landmark_num = i16;
    }

    public void setLog(String str) {
        this.log = str;
    }

    public void setOffset_sys(float f16) {
        this.offset_sys = f16;
    }

    public void setReflectVideo(String str) {
        this.reflect_video = str;
    }

    public void setWidth(int i16) {
        this.width = i16;
    }
}
