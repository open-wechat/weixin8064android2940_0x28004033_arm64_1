package com.tencent.tencentmap.mapsdk.maps.model;

/* loaded from: classes11.dex */
public enum Language implements ILanguage {
    zh(1),
    zh_TW(2),
    en(3);

    private final int thisLanguageType;

    Language(int i16) {
        this.thisLanguageType = i16;
    }

    public static Language wrap(int i16) {
        for (Language language : values()) {
            if (language.getLanguageType() == i16) {
                return language;
            }
        }
        return zh;
    }

    public final int getLanguageType() {
        return this.thisLanguageType;
    }
}
