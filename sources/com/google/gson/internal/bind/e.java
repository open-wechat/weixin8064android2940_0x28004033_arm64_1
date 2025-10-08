package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.internal.b0;
import com.google.gson.internal.c0;
import com.google.gson.internal.u;
import com.google.gson.internal.x;
import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.m;
import com.google.gson.n;
import com.google.gson.p;
import com.google.gson.q;
import com.google.gson.r;
import com.google.gson.s;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.ConcurrentModificationException;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* loaded from: classes11.dex */
public abstract class e {
    public static final r A;
    public static final s B;
    public static final s C;

    /* renamed from: a */
    public static final s f26400a = new TypeAdapters$32(Class.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$1
        @Override // com.google.gson.r
        public Object b(za.b bVar) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // com.google.gson.r
        public void c(za.d dVar, Object obj) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
        }
    }.a());

    /* renamed from: b */
    public static final s f26401b = new TypeAdapters$32(BitSet.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$2
        /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
        @Override // com.google.gson.r
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object b(za.b r7) throws java.io.IOException {
            /*
                r6 = this;
                java.util.BitSet r0 = new java.util.BitSet
                r0.<init>()
                r7.a()
                za.c r1 = r7.I()
                r2 = 0
                r3 = r2
            Le:
                za.c r4 = za.c.END_ARRAY
                if (r1 == r4) goto L6c
                int r4 = r1.ordinal()
                r5 = 5
                if (r4 == r5) goto L3f
                r5 = 6
                if (r4 == r5) goto L38
                r5 = 7
                if (r4 != r5) goto L24
                boolean r1 = r7.u()
                goto L4c
            L24:
                com.google.gson.q r7 = new com.google.gson.q
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r2 = "Invalid bitset value type: "
                r0.<init>(r2)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r7.<init>(r0)
                throw r7
            L38:
                int r1 = r7.y()
                if (r1 == 0) goto L4b
                goto L49
            L3f:
                java.lang.String r1 = r7.E()
                int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L58
                if (r1 == 0) goto L4b
            L49:
                r1 = 1
                goto L4c
            L4b:
                r1 = r2
            L4c:
                if (r1 == 0) goto L51
                r0.set(r3)
            L51:
                int r3 = r3 + 1
                za.c r1 = r7.I()
                goto Le
            L58:
                com.google.gson.q r7 = new com.google.gson.q
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r2 = "Error: Expecting: bitset number value (1, 0), Found: "
                r0.<init>(r2)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r7.<init>(r0)
                throw r7
            L6c:
                r7.i()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.TypeAdapters$2.b(za.b):java.lang.Object");
        }

        @Override // com.google.gson.r
        public void c(za.d dVar, Object obj) throws IOException {
            BitSet bitSet = (BitSet) obj;
            dVar.b();
            int length = bitSet.length();
            for (int i16 = 0; i16 < length; i16++) {
                dVar.v(bitSet.get(i16) ? 1L : 0L);
            }
            dVar.i();
        }
    }.a());

    /* renamed from: c */
    public static final r f26402c;

    /* renamed from: d */
    public static final s f26403d;

    /* renamed from: e */
    public static final s f26404e;

    /* renamed from: f */
    public static final s f26405f;

    /* renamed from: g */
    public static final s f26406g;

    /* renamed from: h */
    public static final s f26407h;

    /* renamed from: i */
    public static final s f26408i;

    /* renamed from: j */
    public static final s f26409j;

    /* renamed from: k */
    public static final r f26410k;

    /* renamed from: l */
    public static final s f26411l;

    /* renamed from: m */
    public static final s f26412m;

    /* renamed from: n */
    public static final r f26413n;

    /* renamed from: o */
    public static final r f26414o;

    /* renamed from: p */
    public static final s f26415p;

    /* renamed from: q */
    public static final s f26416q;

    /* renamed from: r */
    public static final s f26417r;

    /* renamed from: s */
    public static final s f26418s;

    /* renamed from: t */
    public static final s f26419t;

    /* renamed from: u */
    public static final s f26420u;

    /* renamed from: v */
    public static final s f26421v;

    /* renamed from: w */
    public static final s f26422w;

    /* renamed from: x */
    public static final s f26423x;

    /* renamed from: y */
    public static final s f26424y;

    /* renamed from: z */
    public static final s f26425z;

    static {
        r rVar = new r() { // from class: com.google.gson.internal.bind.TypeAdapters$3
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                za.c cVarI = bVar.I();
                if (cVarI != za.c.NULL) {
                    return cVarI == za.c.STRING ? Boolean.valueOf(Boolean.parseBoolean(bVar.E())) : Boolean.valueOf(bVar.u());
                }
                bVar.C();
                return null;
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                dVar.y((Boolean) obj);
            }
        };
        f26402c = new r() { // from class: com.google.gson.internal.bind.TypeAdapters$4
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() != za.c.NULL) {
                    return Boolean.valueOf(bVar.E());
                }
                bVar.C();
                return null;
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                Boolean bool = (Boolean) obj;
                dVar.A(bool == null ? "null" : bool.toString());
            }
        };
        f26403d = new TypeAdapters$33(Boolean.TYPE, Boolean.class, rVar);
        f26404e = new TypeAdapters$33(Byte.TYPE, Byte.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$5
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() == za.c.NULL) {
                    bVar.C();
                    return null;
                }
                try {
                    return Byte.valueOf((byte) bVar.y());
                } catch (NumberFormatException e16) {
                    throw new q(e16);
                }
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                dVar.z((Number) obj);
            }
        });
        f26405f = new TypeAdapters$33(Short.TYPE, Short.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$6
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() == za.c.NULL) {
                    bVar.C();
                    return null;
                }
                try {
                    return Short.valueOf((short) bVar.y());
                } catch (NumberFormatException e16) {
                    throw new q(e16);
                }
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                dVar.z((Number) obj);
            }
        });
        f26406g = new TypeAdapters$33(Integer.TYPE, Integer.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$7
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() == za.c.NULL) {
                    bVar.C();
                    return null;
                }
                try {
                    return Integer.valueOf(bVar.y());
                } catch (NumberFormatException e16) {
                    throw new q(e16);
                }
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                dVar.z((Number) obj);
            }
        });
        f26407h = new TypeAdapters$32(AtomicInteger.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$8
            @Override // com.google.gson.r
            public Object b(za.b bVar) {
                try {
                    return new AtomicInteger(bVar.y());
                } catch (NumberFormatException e16) {
                    throw new q(e16);
                }
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                dVar.v(((AtomicInteger) obj).get());
            }
        }.a());
        f26408i = new TypeAdapters$32(AtomicBoolean.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$9
            @Override // com.google.gson.r
            public Object b(za.b bVar) {
                return new AtomicBoolean(bVar.u());
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                dVar.B(((AtomicBoolean) obj).get());
            }
        }.a());
        f26409j = new TypeAdapters$32(AtomicIntegerArray.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$10
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                ArrayList arrayList = new ArrayList();
                bVar.a();
                while (bVar.n()) {
                    try {
                        arrayList.add(Integer.valueOf(bVar.y()));
                    } catch (NumberFormatException e16) {
                        throw new q(e16);
                    }
                }
                bVar.i();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i16 = 0; i16 < size; i16++) {
                    atomicIntegerArray.set(i16, ((Integer) arrayList.get(i16)).intValue());
                }
                return atomicIntegerArray;
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                dVar.b();
                int length = ((AtomicIntegerArray) obj).length();
                for (int i16 = 0; i16 < length; i16++) {
                    dVar.v(r6.get(i16));
                }
                dVar.i();
            }
        }.a());
        f26410k = new r() { // from class: com.google.gson.internal.bind.TypeAdapters$11
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() == za.c.NULL) {
                    bVar.C();
                    return null;
                }
                try {
                    return Long.valueOf(bVar.z());
                } catch (NumberFormatException e16) {
                    throw new q(e16);
                }
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                dVar.z((Number) obj);
            }
        };
        new r() { // from class: com.google.gson.internal.bind.TypeAdapters$12
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() != za.c.NULL) {
                    return Float.valueOf((float) bVar.v());
                }
                bVar.C();
                return null;
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                dVar.z((Number) obj);
            }
        };
        new r() { // from class: com.google.gson.internal.bind.TypeAdapters$13
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() != za.c.NULL) {
                    return Double.valueOf(bVar.v());
                }
                bVar.C();
                return null;
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                dVar.z((Number) obj);
            }
        };
        f26411l = new TypeAdapters$32(Number.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$14
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                za.c cVarI = bVar.I();
                int iOrdinal = cVarI.ordinal();
                if (iOrdinal == 5 || iOrdinal == 6) {
                    return new u(bVar.E());
                }
                if (iOrdinal == 8) {
                    bVar.C();
                    return null;
                }
                throw new q("Expecting number, got: " + cVarI);
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                dVar.z((Number) obj);
            }
        });
        f26412m = new TypeAdapters$33(Character.TYPE, Character.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$15
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() == za.c.NULL) {
                    bVar.C();
                    return null;
                }
                String strE = bVar.E();
                if (strE.length() == 1) {
                    return Character.valueOf(strE.charAt(0));
                }
                throw new q("Expecting character, got: ".concat(strE));
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                Character ch6 = (Character) obj;
                dVar.A(ch6 == null ? null : String.valueOf(ch6));
            }
        });
        r rVar2 = new r() { // from class: com.google.gson.internal.bind.TypeAdapters$16
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                za.c cVarI = bVar.I();
                if (cVarI != za.c.NULL) {
                    return cVarI == za.c.BOOLEAN ? Boolean.toString(bVar.u()) : bVar.E();
                }
                bVar.C();
                return null;
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                dVar.A((String) obj);
            }
        };
        f26413n = new r() { // from class: com.google.gson.internal.bind.TypeAdapters$17
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() == za.c.NULL) {
                    bVar.C();
                    return null;
                }
                try {
                    return new BigDecimal(bVar.E());
                } catch (NumberFormatException e16) {
                    throw new q(e16);
                }
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                dVar.z((BigDecimal) obj);
            }
        };
        f26414o = new r() { // from class: com.google.gson.internal.bind.TypeAdapters$18
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() == za.c.NULL) {
                    bVar.C();
                    return null;
                }
                try {
                    return new BigInteger(bVar.E());
                } catch (NumberFormatException e16) {
                    throw new q(e16);
                }
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                dVar.z((BigInteger) obj);
            }
        };
        f26415p = new TypeAdapters$32(String.class, rVar2);
        f26416q = new TypeAdapters$32(StringBuilder.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$19
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() != za.c.NULL) {
                    return new StringBuilder(bVar.E());
                }
                bVar.C();
                return null;
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                StringBuilder sb6 = (StringBuilder) obj;
                dVar.A(sb6 == null ? null : sb6.toString());
            }
        });
        f26417r = new TypeAdapters$32(StringBuffer.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$20
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() != za.c.NULL) {
                    return new StringBuffer(bVar.E());
                }
                bVar.C();
                return null;
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                StringBuffer stringBuffer = (StringBuffer) obj;
                dVar.A(stringBuffer == null ? null : stringBuffer.toString());
            }
        });
        f26418s = new TypeAdapters$32(URL.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$21
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() == za.c.NULL) {
                    bVar.C();
                    return null;
                }
                String strE = bVar.E();
                if ("null".equals(strE)) {
                    return null;
                }
                return new URL(strE);
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                URL url = (URL) obj;
                dVar.A(url == null ? null : url.toExternalForm());
            }
        });
        f26419t = new TypeAdapters$32(URI.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$22
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() == za.c.NULL) {
                    bVar.C();
                    return null;
                }
                try {
                    String strE = bVar.E();
                    if ("null".equals(strE)) {
                        return null;
                    }
                    return new URI(strE);
                } catch (URISyntaxException e16) {
                    throw new l(e16);
                }
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                URI uri = (URI) obj;
                dVar.A(uri == null ? null : uri.toASCIIString());
            }
        });
        final r rVar3 = new r() { // from class: com.google.gson.internal.bind.TypeAdapters$23
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() != za.c.NULL) {
                    return InetAddress.getByName(bVar.E());
                }
                bVar.C();
                return null;
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                InetAddress inetAddress = (InetAddress) obj;
                dVar.A(inetAddress == null ? null : inetAddress.getHostAddress());
            }
        };
        final Class<InetAddress> cls = InetAddress.class;
        f26420u = new s() { // from class: com.google.gson.internal.bind.TypeAdapters$35
            @Override // com.google.gson.s
            public r a(i iVar, ya.a aVar) {
                final Class<?> cls2 = aVar.f433343a;
                if (cls.isAssignableFrom(cls2)) {
                    return new r() { // from class: com.google.gson.internal.bind.TypeAdapters$35.1
                        @Override // com.google.gson.r
                        public Object b(za.b bVar) {
                            Object objB = rVar3.b(bVar);
                            if (objB != null) {
                                Class cls3 = cls2;
                                if (!cls3.isInstance(objB)) {
                                    throw new q("Expected a " + cls3.getName() + " but was " + objB.getClass().getName());
                                }
                            }
                            return objB;
                        }

                        @Override // com.google.gson.r
                        public void c(za.d dVar, Object obj) {
                            rVar3.c(dVar, obj);
                        }
                    };
                }
                return null;
            }

            public String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + rVar3 + "]";
            }
        };
        f26421v = new TypeAdapters$32(UUID.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$24
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() != za.c.NULL) {
                    return UUID.fromString(bVar.E());
                }
                bVar.C();
                return null;
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                UUID uuid = (UUID) obj;
                dVar.A(uuid == null ? null : uuid.toString());
            }
        });
        f26422w = new TypeAdapters$32(Currency.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$25
            @Override // com.google.gson.r
            public Object b(za.b bVar) {
                return Currency.getInstance(bVar.E());
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                dVar.A(((Currency) obj).getCurrencyCode());
            }
        }.a());
        f26423x = new s() { // from class: com.google.gson.internal.bind.TypeAdapters$26
            @Override // com.google.gson.s
            public r a(i iVar, ya.a aVar) {
                if (aVar.f433343a != Timestamp.class) {
                    return null;
                }
                iVar.getClass();
                final r rVarD = iVar.d(new ya.a(Date.class));
                return new r(this) { // from class: com.google.gson.internal.bind.TypeAdapters$26.1
                    @Override // com.google.gson.r
                    public Object b(za.b bVar) {
                        Date date = (Date) rVarD.b(bVar);
                        if (date != null) {
                            return new Timestamp(date.getTime());
                        }
                        return null;
                    }

                    @Override // com.google.gson.r
                    public void c(za.d dVar, Object obj) {
                        rVarD.c(dVar, (Timestamp) obj);
                    }
                };
            }
        };
        final r rVar4 = new r() { // from class: com.google.gson.internal.bind.TypeAdapters$27
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException, NumberFormatException {
                if (bVar.I() == za.c.NULL) {
                    bVar.C();
                    return null;
                }
                bVar.b();
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i26 = 0;
                int i27 = 0;
                while (bVar.I() != za.c.END_OBJECT) {
                    String strA = bVar.A();
                    int iY = bVar.y();
                    if ("year".equals(strA)) {
                        i16 = iY;
                    } else if ("month".equals(strA)) {
                        i17 = iY;
                    } else if ("dayOfMonth".equals(strA)) {
                        i18 = iY;
                    } else if ("hourOfDay".equals(strA)) {
                        i19 = iY;
                    } else if ("minute".equals(strA)) {
                        i26 = iY;
                    } else if ("second".equals(strA)) {
                        i27 = iY;
                    }
                }
                bVar.j();
                return new GregorianCalendar(i16, i17, i18, i19, i26, i27);
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                if (((Calendar) obj) == null) {
                    dVar.q();
                    return;
                }
                dVar.c();
                dVar.k("year");
                dVar.v(r4.get(1));
                dVar.k("month");
                dVar.v(r4.get(2));
                dVar.k("dayOfMonth");
                dVar.v(r4.get(5));
                dVar.k("hourOfDay");
                dVar.v(r4.get(11));
                dVar.k("minute");
                dVar.v(r4.get(12));
                dVar.k("second");
                dVar.v(r4.get(13));
                dVar.j();
            }
        };
        final Class<Calendar> cls2 = Calendar.class;
        final Class<GregorianCalendar> cls3 = GregorianCalendar.class;
        f26424y = new s() { // from class: com.google.gson.internal.bind.TypeAdapters$34
            @Override // com.google.gson.s
            public r a(i iVar, ya.a aVar) {
                Class cls4 = aVar.f433343a;
                if (cls4 == cls2 || cls4 == cls3) {
                    return rVar4;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls2.getName() + "+" + cls3.getName() + ",adapter=" + rVar4 + "]";
            }
        };
        f26425z = new TypeAdapters$32(Locale.class, new r() { // from class: com.google.gson.internal.bind.TypeAdapters$28
            @Override // com.google.gson.r
            public Object b(za.b bVar) throws IOException {
                if (bVar.I() == za.c.NULL) {
                    bVar.C();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(bVar.E(), "_");
                String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                return (strNextToken2 == null && strNextToken3 == null) ? new Locale(strNextToken) : strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
            }

            @Override // com.google.gson.r
            public void c(za.d dVar, Object obj) throws IOException {
                Locale locale = (Locale) obj;
                dVar.A(locale == null ? null : locale.toString());
            }
        });
        final r rVar5 = new r() { // from class: com.google.gson.internal.bind.TypeAdapters$29
            @Override // com.google.gson.r
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public k b(za.b bVar) throws IOException {
                int iOrdinal = bVar.I().ordinal();
                if (iOrdinal == 0) {
                    j jVar = new j();
                    bVar.a();
                    while (bVar.n()) {
                        ((ArrayList) jVar.f26457d).add(b(bVar));
                    }
                    bVar.i();
                    return jVar;
                }
                if (iOrdinal == 2) {
                    n nVar = new n();
                    bVar.b();
                    while (bVar.n()) {
                        nVar.f26459d.put(bVar.A(), b(bVar));
                    }
                    bVar.j();
                    return nVar;
                }
                if (iOrdinal == 5) {
                    return new p(bVar.E());
                }
                if (iOrdinal == 6) {
                    return new p(new u(bVar.E()));
                }
                if (iOrdinal == 7) {
                    return new p(Boolean.valueOf(bVar.u()));
                }
                if (iOrdinal != 8) {
                    throw new IllegalArgumentException();
                }
                bVar.C();
                return m.f26458d;
            }

            @Override // com.google.gson.r
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public void c(za.d dVar, k kVar) throws IOException {
                if (kVar == null || (kVar instanceof m)) {
                    dVar.q();
                    return;
                }
                boolean z16 = kVar instanceof p;
                if (z16) {
                    if (!z16) {
                        throw new IllegalStateException("Not a JSON Primitive: " + kVar);
                    }
                    p pVar = (p) kVar;
                    Object obj = pVar.f26460d;
                    if (obj instanceof Number) {
                        dVar.z(pVar.d());
                        return;
                    } else if (obj instanceof Boolean) {
                        dVar.B(obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(pVar.e()));
                        return;
                    } else {
                        dVar.A(pVar.e());
                        return;
                    }
                }
                boolean z17 = kVar instanceof j;
                if (z17) {
                    dVar.b();
                    if (!z17) {
                        throw new IllegalStateException("Not a JSON Array: " + kVar);
                    }
                    Iterator it = ((j) kVar).iterator();
                    while (it.hasNext()) {
                        c(dVar, (k) it.next());
                    }
                    dVar.i();
                    return;
                }
                boolean z18 = kVar instanceof n;
                if (!z18) {
                    throw new IllegalArgumentException("Couldn't write " + kVar.getClass());
                }
                dVar.c();
                if (!z18) {
                    throw new IllegalStateException("Not a JSON Object: " + kVar);
                }
                c0 c0Var = ((x) ((n) kVar).f26459d.entrySet()).f26455d;
                b0 b0Var = c0Var.f26434h.f26334g;
                int i16 = c0Var.f26433g;
                while (true) {
                    b0 b0Var2 = c0Var.f26434h;
                    if (!(b0Var != b0Var2)) {
                        dVar.j();
                        return;
                    }
                    if (b0Var == b0Var2) {
                        throw new NoSuchElementException();
                    }
                    if (c0Var.f26433g != i16) {
                        throw new ConcurrentModificationException();
                    }
                    b0 b0Var3 = b0Var.f26334g;
                    dVar.k((String) b0Var.f26336i);
                    c(dVar, (k) b0Var.f26337m);
                    b0Var = b0Var3;
                }
            }
        };
        A = rVar5;
        final Class<k> cls4 = k.class;
        B = new s() { // from class: com.google.gson.internal.bind.TypeAdapters$35
            @Override // com.google.gson.s
            public r a(i iVar, ya.a aVar) {
                final Class cls22 = aVar.f433343a;
                if (cls4.isAssignableFrom(cls22)) {
                    return new r() { // from class: com.google.gson.internal.bind.TypeAdapters$35.1
                        @Override // com.google.gson.r
                        public Object b(za.b bVar) {
                            Object objB = rVar5.b(bVar);
                            if (objB != null) {
                                Class cls32 = cls22;
                                if (!cls32.isInstance(objB)) {
                                    throw new q("Expected a " + cls32.getName() + " but was " + objB.getClass().getName());
                                }
                            }
                            return objB;
                        }

                        @Override // com.google.gson.r
                        public void c(za.d dVar, Object obj) {
                            rVar5.c(dVar, obj);
                        }
                    };
                }
                return null;
            }

            public String toString() {
                return "Factory[typeHierarchy=" + cls4.getName() + ",adapter=" + rVar5 + "]";
            }
        };
        C = new s() { // from class: com.google.gson.internal.bind.TypeAdapters$30
            @Override // com.google.gson.s
            public r a(i iVar, ya.a aVar) {
                final Class superclass = aVar.f433343a;
                if (!Enum.class.isAssignableFrom(superclass) || superclass == Enum.class) {
                    return null;
                }
                if (!superclass.isEnum()) {
                    superclass = superclass.getSuperclass();
                }
                return new r(superclass) { // from class: com.google.gson.internal.bind.TypeAdapters$EnumTypeAdapter

                    /* renamed from: a, reason: collision with root package name */
                    public final Map f26384a = new HashMap();

                    /* renamed from: b, reason: collision with root package name */
                    public final Map f26385b = new HashMap();

                    {
                        try {
                            for (Enum r46 : (Enum[]) superclass.getEnumConstants()) {
                                String strName = r46.name();
                                va.b bVar = (va.b) superclass.getField(strName).getAnnotation(va.b.class);
                                if (bVar != null) {
                                    strName = bVar.value();
                                    for (String str : bVar.alternate()) {
                                        this.f26384a.put(str, r46);
                                    }
                                }
                                this.f26384a.put(strName, r46);
                                this.f26385b.put(r46, strName);
                            }
                        } catch (NoSuchFieldException e16) {
                            throw new AssertionError(e16);
                        }
                    }

                    @Override // com.google.gson.r
                    public Object b(za.b bVar) throws IOException {
                        if (bVar.I() == za.c.NULL) {
                            bVar.C();
                            return null;
                        }
                        return (Enum) ((HashMap) this.f26384a).get(bVar.E());
                    }

                    @Override // com.google.gson.r
                    public void c(za.d dVar, Object obj) throws IOException {
                        Enum r36 = (Enum) obj;
                        dVar.A(r36 == null ? null : (String) ((HashMap) this.f26385b).get(r36));
                    }
                };
            }
        };
    }

    public static s a(Class cls, r rVar) {
        return new TypeAdapters$32(cls, rVar);
    }

    public static s b(Class cls, Class cls2, r rVar) {
        return new TypeAdapters$33(cls, cls2, rVar);
    }
}
