package org.chromium.net;

/* loaded from: classes15.dex */
public class ConnectionMigrationOptions {
    private final Boolean mAllowNonDefaultNetworkUsage;
    private final Boolean mAllowServerMigration;
    private final Boolean mEnableDefaultNetworkMigration;
    private final Boolean mEnablePathDegradationMigration;
    private final Long mIdleMigrationPeriodSeconds;
    private final Integer mMaxPathDegradingEagerMigrationsCount;
    private final Long mMaxTimeOnNonDefaultNetworkSeconds;
    private final Integer mMaxWriteErrorEagerMigrationsCount;
    private final Boolean mMigrateIdleConnections;
    private final Boolean mRetryPreHandshakeErrorsOnAlternateNetwork;

    public static class Builder {
        private Boolean mAllowNonDefaultNetworkUsage;
        private Boolean mAllowServerMigration;
        private Boolean mEnableDefaultNetworkConnectionMigration;
        private Boolean mEnablePathDegradationMigration;
        private Long mIdleConnectionMigrationPeriodSeconds;
        private Integer mMaxPathDegradingEagerMigrationsCount;
        private Long mMaxTimeOnNonDefaultNetworkSeconds;
        private Integer mMaxWriteErrorEagerMigrationsCount;
        private Boolean mMigrateIdleConnections;
        private Boolean mRetryPreHandshakeErrorsOnAlternateNetwork;

        public Builder allowNonDefaultNetworkUsage(boolean z16) {
            this.mAllowNonDefaultNetworkUsage = Boolean.valueOf(z16);
            return this;
        }

        public Builder allowServerMigration(boolean z16) {
            this.mAllowServerMigration = Boolean.valueOf(z16);
            return this;
        }

        public ConnectionMigrationOptions build() {
            return new ConnectionMigrationOptions(this);
        }

        public Builder enableDefaultNetworkMigration(boolean z16) {
            this.mEnableDefaultNetworkConnectionMigration = Boolean.valueOf(z16);
            return this;
        }

        public Builder enablePathDegradationMigration(boolean z16) {
            this.mEnablePathDegradationMigration = Boolean.valueOf(z16);
            return this;
        }

        public Builder migrateIdleConnections(boolean z16) {
            this.mMigrateIdleConnections = Boolean.valueOf(z16);
            return this;
        }

        public Builder retryPreHandshakeErrorsOnNonDefaultNetwork(boolean z16) {
            this.mRetryPreHandshakeErrorsOnAlternateNetwork = Boolean.valueOf(z16);
            return this;
        }

        public Builder setIdleConnectionMigrationPeriodSeconds(long j16) {
            this.mIdleConnectionMigrationPeriodSeconds = Long.valueOf(j16);
            return this;
        }

        public Builder setMaxPathDegradingNonDefaultNetworkMigrationsCount(int i16) {
            this.mMaxPathDegradingEagerMigrationsCount = Integer.valueOf(i16);
            return this;
        }

        public Builder setMaxTimeOnNonDefaultNetworkSeconds(long j16) {
            this.mMaxTimeOnNonDefaultNetworkSeconds = Long.valueOf(j16);
            return this;
        }

        public Builder setMaxWriteErrorNonDefaultNetworkMigrationsCount(int i16) {
            this.mMaxWriteErrorEagerMigrationsCount = Integer.valueOf(i16);
            return this;
        }
    }

    public @interface Experimental {
    }

    public ConnectionMigrationOptions(Builder builder) {
        this.mEnableDefaultNetworkMigration = builder.mEnableDefaultNetworkConnectionMigration;
        this.mEnablePathDegradationMigration = builder.mEnablePathDegradationMigration;
        this.mAllowServerMigration = builder.mAllowServerMigration;
        this.mMigrateIdleConnections = builder.mMigrateIdleConnections;
        this.mIdleMigrationPeriodSeconds = builder.mIdleConnectionMigrationPeriodSeconds;
        this.mRetryPreHandshakeErrorsOnAlternateNetwork = builder.mRetryPreHandshakeErrorsOnAlternateNetwork;
        this.mAllowNonDefaultNetworkUsage = builder.mAllowNonDefaultNetworkUsage;
        this.mMaxTimeOnNonDefaultNetworkSeconds = builder.mMaxTimeOnNonDefaultNetworkSeconds;
        this.mMaxWriteErrorEagerMigrationsCount = builder.mMaxWriteErrorEagerMigrationsCount;
        this.mMaxPathDegradingEagerMigrationsCount = builder.mMaxPathDegradingEagerMigrationsCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Boolean getAllowNonDefaultNetworkUsage() {
        return this.mAllowNonDefaultNetworkUsage;
    }

    public Boolean getAllowServerMigration() {
        return this.mAllowServerMigration;
    }

    public Boolean getEnableDefaultNetworkMigration() {
        return this.mEnableDefaultNetworkMigration;
    }

    public Boolean getEnablePathDegradationMigration() {
        return this.mEnablePathDegradationMigration;
    }

    public Long getIdleMigrationPeriodSeconds() {
        return this.mIdleMigrationPeriodSeconds;
    }

    public Integer getMaxPathDegradingEagerMigrationsCount() {
        return this.mMaxPathDegradingEagerMigrationsCount;
    }

    public Long getMaxTimeOnNonDefaultNetworkSeconds() {
        return this.mMaxTimeOnNonDefaultNetworkSeconds;
    }

    public Integer getMaxWriteErrorEagerMigrationsCount() {
        return this.mMaxWriteErrorEagerMigrationsCount;
    }

    public Boolean getMigrateIdleConnections() {
        return this.mMigrateIdleConnections;
    }

    public Boolean getRetryPreHandshakeErrorsOnAlternateNetwork() {
        return this.mRetryPreHandshakeErrorsOnAlternateNetwork;
    }
}
