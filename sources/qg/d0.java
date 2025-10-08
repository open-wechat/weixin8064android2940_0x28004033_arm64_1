package qg;

/* loaded from: classes11.dex */
public enum d0 {
    Fp(0),
    Quicken(1),
    Dwarf(2),
    FpUntilQuickenWarmedUp(3),
    DwarfUntilQuickenWarmedUp(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f336625d;

    d0(int i16) {
        this.f336625d = i16;
    }

    @Override // java.lang.Enum
    public String toString() {
        int iOrdinal = ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? "Unreachable." : "Use dwarf-based backtrace before quicken has warmed up." : "Use fp-based backtrace before quicken has warmed up." : "Dwarf-based." : "WeChat QuickenUnwindTable-based." : "FramePointer-based.";
    }
}
