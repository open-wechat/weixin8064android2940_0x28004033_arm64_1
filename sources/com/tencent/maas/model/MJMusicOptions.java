package com.tencent.maas.model;

/* loaded from: classes6.dex */
public class MJMusicOptions {

    /* renamed from: a, reason: collision with root package name */
    public final SourceType f29731a;

    /* renamed from: b, reason: collision with root package name */
    public final MJMusicInfo f29732b;

    public enum SourceType {
        None(0),
        TemplateBuiltin(1),
        Recommendation(2);


        /* renamed from: d, reason: collision with root package name */
        public final int f29737d;

        SourceType(int i16) {
            this.f29737d = i16;
        }

        public int getValue() {
            return this.f29737d;
        }
    }

    private MJMusicOptions(MJMusicInfo mJMusicInfo, int i16) {
        SourceType sourceType;
        SourceType[] sourceTypeArrValues = SourceType.values();
        int length = sourceTypeArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                sourceType = SourceType.None;
                break;
            }
            sourceType = sourceTypeArrValues[i17];
            if (sourceType.getValue() == i16) {
                break;
            } else {
                i17++;
            }
        }
        this.f29731a = sourceType;
        this.f29732b = mJMusicInfo;
    }

    public MJMusicInfo getMusicInfo() {
        return this.f29732b;
    }

    public SourceType getSourceType() {
        return this.f29731a;
    }
}
